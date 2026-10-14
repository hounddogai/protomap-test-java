package com.acme.finance.ops.cashmgmtsync;

import com.acme.customers.v1.CompareHouseholdOptionsRequest;
import com.acme.customers.v1.Household;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.DelegateDeductionApprovalRequest;
import com.acme.payroll.v1.PayStubQueryServiceGrpc;
import com.acme.payroll.v1.ResolvePayStubsRequest;

/** Reads acme.payroll.v1.PayStubQueryService/ResolvePayStubs and hands what it keeps to the target of its kind. */
final class PushPayStubsId {
    private PushPayStubsId() {}

    /** What the job keeps of each ResolvePayStubs response. */
    record Snapshot(String correlationId, String nextPageToken, String message, String status) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void apply(Snapshot snapshot);
    }

    /** Writes snapshots to acme.customers.v1.HouseholdCalculationService. */
    static final class HouseholdCalculationTarget implements Target {
        private final HouseholdCalculationServiceGrpc.HouseholdCalculationServiceBlockingStub stub;

        HouseholdCalculationTarget(ChannelRegistry channels) {
            this.stub = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.compareHouseholdOptions(CompareHouseholdOptionsRequest.newBuilder()
                    .setHouseholdId(snapshot.correlationId())
                    .setHousehold(Household.newBuilder().setParentId(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.payroll.v1.DeductionApprovalService. */
    static final class DeductionApprovalTarget implements Target {
        private final DeductionApprovalServiceGrpc.DeductionApprovalServiceBlockingStub stub;

        DeductionApprovalTarget(ChannelRegistry channels) {
            this.stub = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.delegateDeductionApproval(DelegateDeductionApprovalRequest.newBuilder()
                    .setDetails(DelegateDeductionApprovalRequest.Details.newBuilder().setComment(snapshot.message()))
                    .setReason(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayStubQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubQueryService"));
        var got = origin.resolvePayStubs(ResolvePayStubsRequest.newBuilder().build());
        Snapshot snapshot = new Snapshot(
                got.getResult().getCorrelationId(),
                got.getPageInfo().getNextPageToken(),
                Text.normalize(got.getResult().getMessage()),
                got.getResult().getStatus());
        routePushPayStubsId("household-calculation", snapshot, channels);
    }

    /** Hands a snapshot to the target of its kind. */
    static void routePushPayStubsId(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "household-calculation" -> new HouseholdCalculationTarget(channels);
            case "deduction-approval" -> new DeductionApprovalTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.apply(snapshot);
    }
}
