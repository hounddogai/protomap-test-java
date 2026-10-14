package com.acme.finance.ops.taxopssweeper;

import com.acme.employees.v1.EmployeeQueryServiceGrpc;
import com.acme.employees.v1.PeekEmployeeRequest;
import com.acme.featureflags.v1.CloneFeatureFlagRequest;
import com.acme.featureflags.v1.FeatureFlag;
import com.acme.featureflags.v1.FeatureFlagServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lineage.v1.LineageNodeCalculationServiceGrpc;
import com.acme.lineage.v1.SimulateLineageNodeRequest;
import java.util.Map;

/** Reads acme.lineage.v1.LineageNodeCalculationService/SimulateLineageNode and hands what it keeps to the sink of its kind. */
final class HandOffLineageNodeStatus {
    private HandOffLineageNodeStatus() {}

    /** What the job keeps of each SimulateLineageNode response. */
    record Entry(String status, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Sink {
        void forward(Entry entry);
    }

    /** Hands entries to acme.featureflags.v1.FeatureFlagService. */
    static final class FeatureFlagSink implements Sink {
        private final FeatureFlagServiceGrpc.FeatureFlagServiceBlockingStub stub;

        FeatureFlagSink(ChannelRegistry channels) {
            this.stub = FeatureFlagServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.cloneFeatureFlag(CloneFeatureFlagRequest.newBuilder()
                    .setFeatureFlag(FeatureFlag.newBuilder().setName(entry.currencyCode()))
                    .build());
        }
    }

    /** Hands entries to acme.employees.v1.EmployeeQueryService. */
    static final class EmployeeQuerySink implements Sink {
        private final EmployeeQueryServiceGrpc.EmployeeQueryServiceBlockingStub stub;

        EmployeeQuerySink(ChannelRegistry channels) {
            this.stub = EmployeeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.employees.v1.EmployeeQueryService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.peekEmployee(PeekEmployeeRequest.newBuilder().setEmployeeId(entry.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LineageNodeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeCalculationService"));
        var got = upstream.simulateLineageNode(SimulateLineageNodeRequest.newBuilder().setReason("live-hand-off-lineage-node-status").build());
        Entry entry = new Entry(got.getResult().getStatus(), Text.normalize(got.getBreakdown().getCurrencyCode()));
        routeHandOffLineageNodeStatus("feature-flag", entry, Map.of(
                "feature-flag", new FeatureFlagSink(channels),
                "employee-query", new EmployeeQuerySink(channels)));
    }

    /** Hands an entry to the sink registered for its kind. */
    static void routeHandOffLineageNodeStatus(String kind, Entry entry, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.forward(entry);
    }
}
