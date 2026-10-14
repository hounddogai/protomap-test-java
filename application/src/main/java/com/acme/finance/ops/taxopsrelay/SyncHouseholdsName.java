package com.acme.finance.ops.taxopsrelay;

import com.acme.contracts.v1.EscalateObligationRequest;
import com.acme.contracts.v1.ObligationApprovalServiceGrpc;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.customers.v1.RecalculateHouseholdsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.customers.v1.HouseholdCalculationService/RecalculateHouseholds and hands what it keeps to acme.contracts.v1.ObligationApprovalService. */
final class SyncHouseholdsName {
    private SyncHouseholdsName() {}

    /** What the job keeps of each RecalculateHouseholds response. */
    record Snapshot(String name, String householdId, String correlationId, String parentId) {}

    /** Hands items to acme.contracts.v1.ObligationApprovalService. */
    static final class ObligationApprovalWriter {
        private final ObligationApprovalServiceGrpc.ObligationApprovalServiceBlockingStub stub;

        ObligationApprovalWriter(ChannelRegistry channels) {
            this.stub = ObligationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationApprovalService"));
        }

        void send(Snapshot item) {
            stub.escalateObligation(EscalateObligationRequest.newBuilder()
                    .setReason(item.correlationId())
                    .setObligationId(item.householdId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        var got = source.recalculateHouseholds(RecalculateHouseholdsRequest.newBuilder().setHouseholdId("current-sync-households-name").build());
        Snapshot item = new Snapshot(
                Text.normalize(got.getHousehold().getName()),
                got.getHousehold().getHouseholdId(),
                got.getResult().getCorrelationId(),
                got.getHousehold().getParentId());
        new ObligationApprovalWriter(channels).send(item);
    }
}
