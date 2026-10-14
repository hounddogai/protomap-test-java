package com.acme.finance.ops.creditreconciler;

import com.acme.accounting.v1.AllocationCalculationServiceGrpc;
import com.acme.accounting.v1.CalculateAllocationRequest;
import com.acme.assets.v1.DepreciationCalculationServiceGrpc;
import com.acme.assets.v1.GetDepreciationRatesRequest;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.accounting.v1.AllocationCalculationService/CalculateAllocation and hands what it keeps to acme.assets.v1.DepreciationCalculationService. */
final class ReplayAllocationName {
    private ReplayAllocationName() {}

    /** What the job keeps of each CalculateAllocation response. */
    record Row(String name, String description, String message) {}

    /** Hands snapshots to acme.assets.v1.DepreciationCalculationService. */
    static final class DepreciationCalculationHandoff {
        private final DepreciationCalculationServiceGrpc.DepreciationCalculationServiceBlockingStub stub;

        DepreciationCalculationHandoff(ChannelRegistry channels) {
            this.stub = DepreciationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationCalculationService"));
        }

        void deliver(Row snapshot) {
            stub.getDepreciationRates(GetDepreciationRatesRequest.newBuilder()
                    .setDepreciationId(snapshot.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AllocationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationCalculationService"));
        var found = upstream.calculateAllocation(CalculateAllocationRequest.newBuilder().setReason("current-replay-allocation-name").build());
        Row snapshot = new Row(
                found.getAllocation().getName(),
                found.getAllocation().getDescription(),
                found.getResult().getMessage());
        new DepreciationCalculationHandoff(channels).deliver(snapshot);
    }
}
