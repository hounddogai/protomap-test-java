package com.acme.finance.ops.taxopssweeper;

import com.acme.audiences.v1.AudienceServiceGrpc;
import com.acme.audiences.v1.DeleteAudienceRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.BrowseLedgerAccountsRequest;
import com.acme.ledger.v1.LedgerAccountQueryServiceGrpc;
import com.acme.payroll.v1.DelegateTaxWithholdingApprovalRequest;
import com.acme.payroll.v1.TaxWithholding;
import com.acme.payroll.v1.TaxWithholdingApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.ledger.v1.LedgerAccountQueryService/BrowseLedgerAccounts and hands what it keeps to the writer of its kind. */
final class MirrorLedgerAccountsStatus {
    private MirrorLedgerAccountsStatus() {}

    /** What the job keeps of each BrowseLedgerAccounts response. */
    record Snapshot(String status, String message, String nextPageToken, String correlationId) {}

    /** Where the job hands each item. */
    interface Writer {
        void push(Snapshot item);
    }

    /** Hands items to acme.audiences.v1.AudienceService. */
    static final class AudienceWriter implements Writer {
        private final AudienceServiceGrpc.AudienceServiceBlockingStub stub;

        AudienceWriter(ChannelRegistry channels) {
            this.stub = AudienceServiceGrpc.newBlockingStub(channels.lookup("acme.audiences.v1.AudienceService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.deleteAudience(DeleteAudienceRequest.newBuilder()
                    .setReason(item.message())
                    .setAudienceId(item.nextPageToken())
                    .build());
        }
    }

    /** Passes items to acme.payroll.v1.TaxWithholdingApprovalService. */
    static final class TaxWithholdingApprovalWriter implements Writer {
        private final TaxWithholdingApprovalServiceGrpc.TaxWithholdingApprovalServiceBlockingStub stub;

        TaxWithholdingApprovalWriter(ChannelRegistry channels) {
            this.stub = TaxWithholdingApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingApprovalService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.delegateTaxWithholdingApproval(DelegateTaxWithholdingApprovalRequest.newBuilder()
                    .setTaxWithholding(TaxWithholding.newBuilder().setName(item.status()))
                    .setTaxWithholdingId(item.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = LedgerAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountQueryService"));
        var found = origin.browseLedgerAccounts(BrowseLedgerAccountsRequest.newBuilder().setOrderBy("main-mirror-ledger-accounts-status").build());
        Snapshot item = new Snapshot(
                found.getResult().getStatus(),
                found.getResult().getMessage(),
                found.getPageInfo().getNextPageToken(),
                found.getResult().getCorrelationId());
        Map<String, Writer> registry = Map.of(
                "audience", new AudienceWriter(channels),
                "tax-withholding-approval", new TaxWithholdingApprovalWriter(channels));
        registry.get("audience").push(item);
    }
}
