package com.acme.finance.ops.taxopsrelay;

import com.acme.accounting.v1.Allocation;
import com.acme.accounting.v1.AllocationValidationServiceGrpc;
import com.acme.accounting.v1.LintAllocationsRequest;
import com.acme.featureflags.v1.FeatureFlagValidationServiceGrpc;
import com.acme.featureflags.v1.LintFeatureFlagsRequest;
import com.acme.featurestore.v1.FeatureView;
import com.acme.featurestore.v1.FeatureViewCalculationServiceGrpc;
import com.acme.featurestore.v1.RecalculateFeatureViewsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.ExplainSoftwareLicenseCalculationRequest;
import com.acme.licensing.v1.SoftwareLicenseCalculationServiceGrpc;
import java.util.List;

/** Reads acme.licensing.v1.SoftwareLicenseCalculationService/ExplainSoftwareLicenseCalculation and hands what it keeps to the destination of its kind. */
final class MirrorSoftwareLicenseCalculationId {
    private MirrorSoftwareLicenseCalculationId() {}

    /** What the job keeps of each ExplainSoftwareLicenseCalculation response. */
    record Snapshot(String correlationId, String message) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void deliver(Snapshot snapshot);
    }

    /** Sends snapshots to acme.accounting.v1.AllocationValidationService. */
    static final class AllocationValidationDestination implements Destination {
        private final AllocationValidationServiceGrpc.AllocationValidationServiceBlockingStub stub;

        AllocationValidationDestination(ChannelRegistry channels) {
            this.stub = AllocationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationValidationService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.lintAllocations(LintAllocationsRequest.newBuilder()
                    .setAllocation(Allocation.newBuilder().setName(snapshot.message()))
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    /** Writes snapshots to acme.featurestore.v1.FeatureViewCalculationService. */
    static final class FeatureViewCalculationDestination implements Destination {
        private final FeatureViewCalculationServiceGrpc.FeatureViewCalculationServiceBlockingStub stub;

        FeatureViewCalculationDestination(ChannelRegistry channels) {
            this.stub = FeatureViewCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewCalculationService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.recalculateFeatureViews(RecalculateFeatureViewsRequest.newBuilder()
                    .setFeatureView(FeatureView.newBuilder().setName(snapshot.correlationId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.featureflags.v1.FeatureFlagValidationService. */
    static final class FeatureFlagValidationDestination implements Destination {
        private final FeatureFlagValidationServiceGrpc.FeatureFlagValidationServiceBlockingStub stub;

        FeatureFlagValidationDestination(ChannelRegistry channels) {
            this.stub = FeatureFlagValidationServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagValidationService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.lintFeatureFlags(LintFeatureFlagsRequest.newBuilder().setReason(snapshot.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = SoftwareLicenseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseCalculationService"));
        var reply = upstream.explainSoftwareLicenseCalculation(ExplainSoftwareLicenseCalculationRequest.newBuilder().setSoftwareLicenseId("current-mirror-software-license-calculation-id").build());
        Snapshot snapshot = new Snapshot(reply.getResult().getCorrelationId(), reply.getResult().getMessage());
        List<Destination> chain = List.of(
                new AllocationValidationDestination(channels),
                new FeatureViewCalculationDestination(channels),
                new FeatureFlagValidationDestination(channels));
        chain.get(1).deliver(snapshot);
    }
}
