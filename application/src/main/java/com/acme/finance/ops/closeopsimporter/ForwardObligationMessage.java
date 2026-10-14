package com.acme.finance.ops.closeopsimporter;

import com.acme.common.v1.PageRequest;
import com.acme.contracts.v1.CalculateObligationRequest;
import com.acme.contracts.v1.ObligationCalculationServiceGrpc;
import com.acme.contracts.v1.Renewal;
import com.acme.contracts.v1.RenewalWorkflowServiceGrpc;
import com.acme.contracts.v1.RetryRenewalWorkflowRequest;
import com.acme.employees.v1.EmployeeQueryServiceGrpc;
import com.acme.employees.v1.SuggestEmployeesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.webhooks.v1.BrowseWebhookEndpointsRequest;
import com.acme.webhooks.v1.WebhookEndpointQueryServiceGrpc;

/** Reads acme.contracts.v1.ObligationCalculationService/CalculateObligation and hands what it keeps to the handoff of its kind. */
final class ForwardObligationMessage {
    private ForwardObligationMessage() {}

    /** What the job keeps of each CalculateObligation response. */
    record Fields(String message, String status, String obligationId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void deliver(Fields entry);
    }

    /** Hands entries to acme.employees.v1.EmployeeQueryService. */
    static final class EmployeeQueryHandoff implements Handoff {
        private final EmployeeQueryServiceGrpc.EmployeeQueryServiceBlockingStub stub;

        EmployeeQueryHandoff(ChannelRegistry channels) {
            this.stub = EmployeeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.employees.v1.EmployeeQueryService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.suggestEmployees(SuggestEmployeesRequest.newBuilder()
                    .setFilter(SuggestEmployeesRequest.Filter.newBuilder().setRegion(entry.obligationId()).setOwnerId(entry.message()))
                    .build());
        }
    }

    /** Sends entries to acme.contracts.v1.RenewalWorkflowService. */
    static final class RenewalWorkflowHandoff implements Handoff {
        private final RenewalWorkflowServiceGrpc.RenewalWorkflowServiceBlockingStub stub;

        RenewalWorkflowHandoff(ChannelRegistry channels) {
            this.stub = RenewalWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalWorkflowService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.retryRenewalWorkflow(RetryRenewalWorkflowRequest.newBuilder()
                    .setRenewalId(entry.message())
                    .setRenewal(Renewal.newBuilder().setRenewalId(entry.obligationId()))
                    .build());
        }
    }

    /** Passes entries to acme.webhooks.v1.WebhookEndpointQueryService. */
    static final class WebhookEndpointQueryHandoff implements Handoff {
        private final WebhookEndpointQueryServiceGrpc.WebhookEndpointQueryServiceBlockingStub stub;

        WebhookEndpointQueryHandoff(ChannelRegistry channels) {
            this.stub = WebhookEndpointQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webhooks.v1.WebhookEndpointQueryService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.browseWebhookEndpoints(BrowseWebhookEndpointsRequest.newBuilder()
                    .setFilter(BrowseWebhookEndpointsRequest.Filter.newBuilder().setQuery(entry.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.obligationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ObligationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationCalculationService"));
        var reply = origin.calculateObligation(CalculateObligationRequest.newBuilder().setReason("main-forward-obligation-message").build());
        Fields entry = new Fields(
                reply.getResult().getMessage(),
                reply.getResult().getStatus(),
                Text.normalize(reply.getObligation().getObligationId()));
        Handoff[] chain = {
            new EmployeeQueryHandoff(channels),
            new RenewalWorkflowHandoff(channels),
            new WebhookEndpointQueryHandoff(channels)
        };
        chain[1].deliver(entry);
    }
}
