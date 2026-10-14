package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.FixedAssetQueryServiceGrpc;
import com.acme.assets.v1.SummarizeFixedAssetsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.GetLoanApprovalStatusRequest;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.payroll.v1.PayRun;
import com.acme.payroll.v1.PayRunApprovalServiceGrpc;
import com.acme.payroll.v1.RecallPayRunRequest;
import java.util.Map;

/** Reads acme.assets.v1.FixedAssetQueryService/SummarizeFixedAssets and hands what it keeps to the sink of its kind. */
final class MirrorFixedAssetsId {
    private MirrorFixedAssetsId() {}

    /** What the job keeps of each SummarizeFixedAssets response. */
    record Snapshot(String correlationId, String timezone, String message) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Snapshot row);
    }

    /** Sends rows to acme.payroll.v1.PayRunApprovalService. */
    static final class PayRunApprovalSink implements Sink {
        private final PayRunApprovalServiceGrpc.PayRunApprovalServiceBlockingStub stub;

        PayRunApprovalSink(ChannelRegistry channels) {
            this.stub = PayRunApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunApprovalService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.recallPayRun(RecallPayRunRequest.newBuilder()
                    .setPayRun(PayRun.newBuilder().setPayRunId(row.correlationId()))
                    .build());
        }
    }

    /** Hands rows to acme.lending.v1.LoanApprovalService. */
    static final class LoanApprovalSink implements Sink {
        private final LoanApprovalServiceGrpc.LoanApprovalServiceBlockingStub stub;

        LoanApprovalSink(ChannelRegistry channels) {
            this.stub = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.getLoanApprovalStatus(GetLoanApprovalStatusRequest.newBuilder().setLoanId(row.timezone()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FixedAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetQueryService"));
        var response = origin.summarizeFixedAssets(SummarizeFixedAssetsRequest.newBuilder().setReason("live-mirror-fixed-assets-id").build());
        Snapshot row = new Snapshot(
                response.getResult().getCorrelationId(),
                response.getPeriod().getTimezone(),
                Text.normalize(response.getResult().getMessage()));
        Map<String, Sink> registry = Map.of(
                "pay-run-approval", new PayRunApprovalSink(channels),
                "loan-approval", new LoanApprovalSink(channels));
        registry.get("pay-run-approval").send(row);
    }
}
