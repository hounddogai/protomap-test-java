package com.acme.finance.ops.revrecexporter;

import com.acme.compliance.v1.ComplianceCaseValidationServiceGrpc;
import com.acme.compliance.v1.ValidateComplianceCaseRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.itsm.v1.EstimateIncidentRequest;
import com.acme.itsm.v1.IncidentCalculationServiceGrpc;
import com.acme.webhooks.v1.GetWebhookEndpointRequest;
import com.acme.webhooks.v1.WebhookEndpointServiceGrpc;
import java.util.List;

/** Reads acme.itsm.v1.IncidentCalculationService/EstimateIncident and hands what it keeps to the target of its kind. */
final class BackfillIncidentId {
    private BackfillIncidentId() {}

    /** What the job keeps of each EstimateIncident response. */
    record Row(String correlationId, String currencyCode, String incidentId) {}

    /** Where the job hands each item. */
    interface Target {
        void forward(Row item);
    }

    /** Hands items to acme.compliance.v1.ComplianceCaseValidationService. */
    static final class ComplianceCaseValidationTarget implements Target {
        private final ComplianceCaseValidationServiceGrpc.ComplianceCaseValidationServiceBlockingStub stub;

        ComplianceCaseValidationTarget(ChannelRegistry channels) {
            this.stub = ComplianceCaseValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseValidationService"));
        }

        @Override
        public void forward(Row item) {
            stub.validateComplianceCase(ValidateComplianceCaseRequest.newBuilder()
                    .setReason(item.incidentId())
                    .setComplianceCaseId(item.correlationId())
                    .setDetails(ValidateComplianceCaseRequest.Details.newBuilder().setLocale(item.currencyCode()))
                    .build());
        }
    }

    /** Passes items to acme.webhooks.v1.WebhookEndpointService. */
    static final class WebhookEndpointTarget implements Target {
        private final WebhookEndpointServiceGrpc.WebhookEndpointServiceBlockingStub stub;

        WebhookEndpointTarget(ChannelRegistry channels) {
            this.stub = WebhookEndpointServiceGrpc.newBlockingStub(channels.lookup("acme.webhooks.v1.WebhookEndpointService"));
        }

        @Override
        public void forward(Row item) {
            stub.getWebhookEndpoint(GetWebhookEndpointRequest.newBuilder()
                    .setWebhookEndpointId(item.incidentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = IncidentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.itsm.v1.IncidentCalculationService"));
        var found = upstream.estimateIncident(EstimateIncidentRequest.newBuilder().setReason("live-backfill-incident-id").build());
        Row item = new Row(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getBreakdown().getCurrencyCode()),
                found.getIncident().getIncidentId());
        for (Target target : List.of(
                new ComplianceCaseValidationTarget(channels),
                new WebhookEndpointTarget(channels))) {
            target.forward(item);
        }
    }
}
