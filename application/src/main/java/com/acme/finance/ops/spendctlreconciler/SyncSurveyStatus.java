package com.acme.finance.ops.spendctlreconciler;

import com.acme.drivers.v1.DriverServiceGrpc;
import com.acme.drivers.v1.GetDriverRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyValidationServiceGrpc;
import com.acme.insurance.v1.PreviewPolicyRequest;
import com.acme.surveys.v1.LookupSurveyRequest;
import com.acme.surveys.v1.SurveyQueryServiceGrpc;
import java.util.Map;

/** Reads acme.surveys.v1.SurveyQueryService/LookupSurvey and hands what it keeps to the destination of its kind. */
final class SyncSurveyStatus {
    private SyncSurveyStatus() {}

    /** What the job keeps of each LookupSurvey response. */
    record Snapshot(String status, String number, String correlationId, String message) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void write(Snapshot snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.PolicyValidationService. */
    static final class PolicyValidationDestination implements Destination {
        private final PolicyValidationServiceGrpc.PolicyValidationServiceBlockingStub stub;

        PolicyValidationDestination(ChannelRegistry channels) {
            this.stub = PolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyValidationService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.previewPolicy(PreviewPolicyRequest.newBuilder()
                    .setReason(snapshot.number())
                    .setPolicyId(snapshot.message())
                    .setPolicy(Policy.newBuilder().setPolicyId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Passes snapshots to acme.drivers.v1.DriverService. */
    static final class DriverDestination implements Destination {
        private final DriverServiceGrpc.DriverServiceBlockingStub stub;

        DriverDestination(ChannelRegistry channels) {
            this.stub = DriverServiceGrpc.newBlockingStub(channels.lookup("acme.drivers.v1.DriverService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.getDriver(GetDriverRequest.newBuilder().setDriverId(snapshot.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = SurveyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.surveys.v1.SurveyQueryService"));
        var response = origin.lookupSurvey(LookupSurveyRequest.newBuilder().setSurveyId("default-sync-survey-status").build());
        Snapshot snapshot = new Snapshot(
                response.getResult().getStatus(),
                response.getSurvey().getNumber(),
                response.getResult().getCorrelationId(),
                response.getResult().getMessage());
        Map<String, Destination> registry = Map.of(
                "policy-validation", new PolicyValidationDestination(channels),
                "driver", new DriverDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("policy-validation")) {
                continue;
            }
            registry.get(kind).write(snapshot);
        }
    }
}
