package com.acme.finance.ops.fpnareplicator;

import com.acme.expenses.v1.ExpensePolicyLifecycleServiceGrpc;
import com.acme.expenses.v1.SuspendExpensePolicyRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.ScheduleCoverageExpiryRequest;
import com.acme.telematics.v1.PeekTelemetryReadingRequest;
import com.acme.telematics.v1.TelemetryReadingQueryServiceGrpc;
import java.util.Map;

/** Reads acme.telematics.v1.TelemetryReadingQueryService/PeekTelemetryReading and hands what it keeps to the target of its kind. */
final class SettleTelemetryReadingSource {
    private SettleTelemetryReadingSource() {}

    /** What the job keeps of each PeekTelemetryReading response. */
    record Row(String source, String telemetryReadingId, String correlationId) {}

    /** Where the job hands each item. */
    interface Target {
        void push(Row item);
    }

    /** Sends items to acme.insurance.v1.CoverageLifecycleService. */
    static final class CoverageLifecycleTarget implements Target {
        private final CoverageLifecycleServiceGrpc.CoverageLifecycleServiceBlockingStub stub;

        CoverageLifecycleTarget(ChannelRegistry channels) {
            this.stub = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        }

        @Override
        public void push(Row item) {
            stub.scheduleCoverageExpiry(ScheduleCoverageExpiryRequest.newBuilder()
                    .setCoverage(Coverage.newBuilder().setDescription(item.telemetryReadingId()))
                    .build());
        }
    }

    /** Writes items to acme.expenses.v1.ExpensePolicyLifecycleService. */
    static final class ExpensePolicyLifecycleTarget implements Target {
        private final ExpensePolicyLifecycleServiceGrpc.ExpensePolicyLifecycleServiceBlockingStub stub;

        ExpensePolicyLifecycleTarget(ChannelRegistry channels) {
            this.stub = ExpensePolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyLifecycleService"));
        }

        @Override
        public void push(Row item) {
            stub.suspendExpensePolicy(SuspendExpensePolicyRequest.newBuilder()
                    .setExpensePolicyId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TelemetryReadingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingQueryService"));
        var got = upstream.peekTelemetryReading(PeekTelemetryReadingRequest.newBuilder().setTelemetryReadingId("nightly-settle-telemetry-reading-source").build());
        Row item = new Row(
                got.getTelemetryReading().getSource(),
                got.getTelemetryReading().getTelemetryReadingId(),
                got.getTelemetryReading().getCorrelationId());
        Map<String, Target> registry = Map.of(
                "coverage-lifecycle", new CoverageLifecycleTarget(channels),
                "expense-policy-lifecycle", new ExpensePolicyLifecycleTarget(channels));
        registry.get("expense-policy-lifecycle").push(item);
    }
}
