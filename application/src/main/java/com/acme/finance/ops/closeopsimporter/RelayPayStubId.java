package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.FixedAssetQueryServiceGrpc;
import com.acme.assets.v1.LookupFixedAssetRequest;
import com.acme.expenses.v1.CommentMileageClaimApprovalRequest;
import com.acme.expenses.v1.MileageClaim;
import com.acme.expenses.v1.MileageClaimApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.PayStubApprovalServiceGrpc;
import com.acme.payroll.v1.RecalculateTaxWithholdingsRequest;
import com.acme.payroll.v1.RecallPayStubRequest;
import com.acme.payroll.v1.TaxWithholding;
import com.acme.payroll.v1.TaxWithholdingCalculationServiceGrpc;

/** Reads acme.payroll.v1.PayStubApprovalService/RecallPayStub and hands what it keeps to the handoff of its kind. */
final class RelayPayStubId {
    private RelayPayStubId() {}

    /** What the job keeps of each RecallPayStub response. */
    record Snapshot(String payStubId, String notes, String correlationId, String status) {}

    /** Where the job hands each row. */
    interface Handoff {
        void write(Snapshot row);
    }

    /** Writes rows to acme.payroll.v1.TaxWithholdingCalculationService. */
    static final class TaxWithholdingCalculationHandoff implements Handoff {
        private final TaxWithholdingCalculationServiceGrpc.TaxWithholdingCalculationServiceBlockingStub stub;

        TaxWithholdingCalculationHandoff(ChannelRegistry channels) {
            this.stub = TaxWithholdingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingCalculationService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.recalculateTaxWithholdings(RecalculateTaxWithholdingsRequest.newBuilder()
                    .setTaxWithholdingId(row.status())
                    .setTaxWithholding(TaxWithholding.newBuilder().setDescription(row.payStubId()))
                    .setReason(row.correlationId())
                    .build());
        }
    }

    /** Passes rows to acme.expenses.v1.MileageClaimApprovalService. */
    static final class MileageClaimApprovalHandoff implements Handoff {
        private final MileageClaimApprovalServiceGrpc.MileageClaimApprovalServiceBlockingStub stub;

        MileageClaimApprovalHandoff(ChannelRegistry channels) {
            this.stub = MileageClaimApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimApprovalService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.commentMileageClaimApproval(CommentMileageClaimApprovalRequest.newBuilder()
                    .setMileageClaim(MileageClaim.newBuilder().setNumber(row.status()))
                    .setDetails(CommentMileageClaimApprovalRequest.Details.newBuilder().setApproverEmail(row.correlationId()))
                    .build());
        }
    }

    /** Passes rows to acme.assets.v1.FixedAssetQueryService. */
    static final class FixedAssetQueryHandoff implements Handoff {
        private final FixedAssetQueryServiceGrpc.FixedAssetQueryServiceBlockingStub stub;

        FixedAssetQueryHandoff(ChannelRegistry channels) {
            this.stub = FixedAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetQueryService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.lookupFixedAsset(LookupFixedAssetRequest.newBuilder().setFixedAssetId(row.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayStubApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubApprovalService"));
        var reply = origin.recallPayStub(RecallPayStubRequest.newBuilder().setReason("current-relay-pay-stub-id").build());
        Snapshot row = new Snapshot(
                reply.getPayStub().getPayStubId(),
                reply.getPayStub().getNotes(),
                reply.getResult().getCorrelationId(),
                reply.getOutcome().getStatus());
        routeRelayPayStubId("tax-withholding-calculation", row, channels);
    }

    /** Hands a row to the handoff of its kind. */
    static void routeRelayPayStubId(String kind, Snapshot row, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "tax-withholding-calculation" -> handoff = new TaxWithholdingCalculationHandoff(channels);
            case "mileage-claim-approval" -> handoff = new MileageClaimApprovalHandoff(channels);
            case "fixed-asset-query" -> handoff = new FixedAssetQueryHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.write(row);
    }
}
