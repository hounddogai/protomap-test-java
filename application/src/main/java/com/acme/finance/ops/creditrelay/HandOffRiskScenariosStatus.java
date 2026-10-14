package com.acme.finance.ops.creditrelay;

import com.acme.assets.v1.DisposalReportingServiceGrpc;
import com.acme.assets.v1.ShareDisposalReportRequest;
import com.acme.banking.v1.BankAccount;
import com.acme.banking.v1.BankAccountWorkflowServiceGrpc;
import com.acme.banking.v1.SignalBankAccountWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.LedgerAccountHistoryServiceGrpc;
import com.acme.ledger.v1.PruneLedgerAccountVersionsRequest;
import com.acme.risk.v1.BrowseRiskScenariosRequest;
import com.acme.risk.v1.RiskScenarioQueryServiceGrpc;
import java.util.List;

/** Reads acme.risk.v1.RiskScenarioQueryService/BrowseRiskScenarios and hands what it keeps to the writer of its kind. */
final class HandOffRiskScenariosStatus {
    private HandOffRiskScenariosStatus() {}

    /** What the job keeps of each BrowseRiskScenarios response. */
    record Row(String status, String nextPageToken, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void write(Row snapshot);
    }

    /** Hands snapshots to acme.assets.v1.DisposalReportingService. */
    static final class DisposalReportingWriter implements Writer {
        private final DisposalReportingServiceGrpc.DisposalReportingServiceBlockingStub stub;

        DisposalReportingWriter(ChannelRegistry channels) {
            this.stub = DisposalReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalReportingService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.shareDisposalReport(ShareDisposalReportRequest.newBuilder()
                    .setDetails(ShareDisposalReportRequest.Details.newBuilder().setTemplateId(snapshot.nextPageToken()))
                    .setDisposalId(snapshot.correlationId())
                    .build());
        }
    }

    /** Sends snapshots to acme.banking.v1.BankAccountWorkflowService. */
    static final class BankAccountWorkflowWriter implements Writer {
        private final BankAccountWorkflowServiceGrpc.BankAccountWorkflowServiceBlockingStub stub;

        BankAccountWorkflowWriter(ChannelRegistry channels) {
            this.stub = BankAccountWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.BankAccountWorkflowService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.signalBankAccountWorkflow(SignalBankAccountWorkflowRequest.newBuilder()
                    .setDetails(SignalBankAccountWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.nextPageToken()))
                    .setBankAccount(BankAccount.newBuilder().setCurrencyCode(snapshot.correlationId()))
                    .setBankAccountId(snapshot.status())
                    .build());
        }
    }

    /** Writes snapshots to acme.ledger.v1.LedgerAccountHistoryService. */
    static final class LedgerAccountHistoryWriter implements Writer {
        private final LedgerAccountHistoryServiceGrpc.LedgerAccountHistoryServiceBlockingStub stub;

        LedgerAccountHistoryWriter(ChannelRegistry channels) {
            this.stub = LedgerAccountHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountHistoryService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.pruneLedgerAccountVersions(PruneLedgerAccountVersionsRequest.newBuilder()
                    .setReason(snapshot.nextPageToken())
                    .setEtag(snapshot.status())
                    .setLedgerAccountId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = RiskScenarioQueryServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioQueryService"));
        var found = reader.browseRiskScenarios(BrowseRiskScenariosRequest.newBuilder().setOrderBy("current-hand-off-risk-scenarios-status").build());
        Row snapshot = new Row(
                found.getResult().getStatus(),
                Text.normalize(found.getPageInfo().getNextPageToken()),
                found.getResult().getCorrelationId());
        List<Writer> chain = List.of(
                new DisposalReportingWriter(channels),
                new BankAccountWorkflowWriter(channels),
                new LedgerAccountHistoryWriter(channels));
        chain.get(2).write(snapshot);
    }
}
