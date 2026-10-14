package com.acme.finance.ops.revrecexporter;

import com.acme.audit.v1.RetentionPolicyNotificationServiceGrpc;
import com.acme.audit.v1.UnsubscribeRetentionPolicyUpdatesRequest;
import com.acme.certificates.v1.CertificateServiceGrpc;
import com.acme.certificates.v1.ListCertificatesRequest;
import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceValidationServiceGrpc;
import com.acme.customers.v1.ValidatePreferenceRequest;
import com.acme.featurestore.v1.ExplainFeatureViewCalculationRequest;
import com.acme.featurestore.v1.FeatureView;
import com.acme.featurestore.v1.FeatureViewCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.QuoteBuildingRequest;
import java.util.Map;

/** Reads acme.audit.v1.RetentionPolicyNotificationService/UnsubscribeRetentionPolicyUpdates and hands what it keeps to the handoff of its kind. */
final class ReplayRetentionPolicyUpdatesStatus {
    private ReplayRetentionPolicyUpdatesStatus() {}

    /** What the job keeps of each UnsubscribeRetentionPolicyUpdates response. */
    record Row(String status, String description, String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void send(Row snapshot);
    }

    /** Sends snapshots to acme.certificates.v1.CertificateService. */
    static final class CertificateHandoff implements Handoff {
        private final CertificateServiceGrpc.CertificateServiceBlockingStub stub;

        CertificateHandoff(ChannelRegistry channels) {
            this.stub = CertificateServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.listCertificates(ListCertificatesRequest.newBuilder()
                    .setFilter(ListCertificatesRequest.Filter.newBuilder().setQuery(snapshot.status()))
                    .build());
        }
    }

    /** Passes snapshots to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationHandoff implements Handoff {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationHandoff(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.quoteBuilding(QuoteBuildingRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .setDetails(QuoteBuildingRequest.Details.newBuilder().setCurrencyCode(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.featurestore.v1.FeatureViewCalculationService. */
    static final class FeatureViewCalculationHandoff implements Handoff {
        private final FeatureViewCalculationServiceGrpc.FeatureViewCalculationServiceBlockingStub stub;

        FeatureViewCalculationHandoff(ChannelRegistry channels) {
            this.stub = FeatureViewCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewCalculationService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.explainFeatureViewCalculation(ExplainFeatureViewCalculationRequest.newBuilder()
                    .setFeatureViewId(snapshot.description())
                    .setDetails(ExplainFeatureViewCalculationRequest.Details.newBuilder().setLocale(snapshot.message()))
                    .setFeatureView(FeatureView.newBuilder().setFeatureViewId(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.customers.v1.PreferenceValidationService. */
    static final class PreferenceValidationHandoff implements Handoff {
        private final PreferenceValidationServiceGrpc.PreferenceValidationServiceBlockingStub stub;

        PreferenceValidationHandoff(ChannelRegistry channels) {
            this.stub = PreferenceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceValidationService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.validatePreference(ValidatePreferenceRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setName(snapshot.message()).setDescription(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RetentionPolicyNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyNotificationService"));
        var reply = source.unsubscribeRetentionPolicyUpdates(UnsubscribeRetentionPolicyUpdatesRequest.newBuilder().setRetentionPolicyId("nightly-replay-retention-policy-updates-status").build());
        Row snapshot = new Row(
                Text.normalize(reply.getOutcome().getStatus()),
                reply.getRetentionPolicy().getDescription(),
                Text.normalize(reply.getOutcome().getMessage()),
                reply.getResult().getCorrelationId());
        Map<String, Handoff> registry = Map.of(
                "certificate", new CertificateHandoff(channels),
                "building-calculation", new BuildingCalculationHandoff(channels),
                "feature-view-calculation", new FeatureViewCalculationHandoff(channels),
                "preference-validation", new PreferenceValidationHandoff(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("certificate")) {
                continue;
            }
            registry.get(kind).send(snapshot);
        }
    }
}
