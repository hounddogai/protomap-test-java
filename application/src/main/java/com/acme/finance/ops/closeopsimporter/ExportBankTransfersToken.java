package com.acme.finance.ops.closeopsimporter;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.labeling.v1.CompareLabelingTaskOptionsRequest;
import com.acme.labeling.v1.LabelingTaskCalculationServiceGrpc;
import com.acme.payroll.v1.BrowsePayRunsRequest;
import com.acme.payroll.v1.PayRunQueryServiceGrpc;
import com.acme.treasury.v1.BankTransferQueryServiceGrpc;
import com.acme.treasury.v1.BrowseBankTransfersRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.treasury.v1.BankTransferQueryService/BrowseBankTransfers and hands what it keeps to the handoff of its kind. */
final class ExportBankTransfersToken {
    private ExportBankTransfersToken() {}

    /** What the job keeps of each BrowseBankTransfers response. */
    record Snapshot(String nextPageToken, String message, String correlationId) {}

    /** Where the job hands each row. */
    interface Handoff {
        void write(Snapshot row);
    }

    /** Hands rows to acme.payroll.v1.PayRunQueryService. */
    static final class PayRunQueryHandoff implements Handoff {
        private final PayRunQueryServiceGrpc.PayRunQueryServiceBlockingStub stub;

        PayRunQueryHandoff(ChannelRegistry channels) {
            this.stub = PayRunQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunQueryService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.browsePayRuns(BrowsePayRunsRequest.newBuilder()
                    .setFilter(BrowsePayRunsRequest.Filter.newBuilder().setQuery(row.correlationId()))
                    .setOrderBy(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.labeling.v1.LabelingTaskCalculationService. */
    static final class LabelingTaskCalculationHandoff implements Handoff {
        private final LabelingTaskCalculationServiceGrpc.LabelingTaskCalculationServiceBlockingStub stub;

        LabelingTaskCalculationHandoff(ChannelRegistry channels) {
            this.stub = LabelingTaskCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskCalculationService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.compareLabelingTaskOptions(CompareLabelingTaskOptionsRequest.newBuilder()
                    .setReason(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BankTransferQueryServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferQueryService"));
        var response = upstream.browseBankTransfers(BrowseBankTransfersRequest.newBuilder().setOrderBy("main-export-bank-transfers-token").build());
        Snapshot row = new Snapshot(
                Text.normalize(response.getPageInfo().getNextPageToken()),
                response.getResult().getMessage(),
                response.getResult().getCorrelationId());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "pay-run-query", () -> new PayRunQueryHandoff(channels),
                "labeling-task-calculation", () -> new LabelingTaskCalculationHandoff(channels));
        factories.get("pay-run-query").get().write(row);
    }
}
