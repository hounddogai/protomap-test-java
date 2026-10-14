package com.acme.finance.ops.taxopssweeper;

import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceValidationServiceGrpc;
import com.acme.customers.v1.PreviewPreferenceRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CalculateLoanRequest;
import com.acme.lending.v1.LoanCalculationServiceGrpc;
import com.acme.webhooks.v1.CountWebhookEndpointsRequest;
import com.acme.webhooks.v1.WebhookEndpointQueryServiceGrpc;
import java.util.Map;

/** Reads acme.lending.v1.LoanCalculationService/CalculateLoan and hands what it keeps to the handoff of its kind. */
final class BackfillLoanId {
    private BackfillLoanId() {}

    /** What the job keeps of each CalculateLoan response. */
    record Entry(String loanId, String currencyCode) {}

    /** Where the job hands each item. */
    interface Handoff {
        void forward(Entry item);
    }

    /** Hands items to acme.webhooks.v1.WebhookEndpointQueryService. */
    static final class WebhookEndpointQueryHandoff implements Handoff {
        private final WebhookEndpointQueryServiceGrpc.WebhookEndpointQueryServiceBlockingStub stub;

        WebhookEndpointQueryHandoff(ChannelRegistry channels) {
            this.stub = WebhookEndpointQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webhooks.v1.WebhookEndpointQueryService"));
        }

        @Override
        public void forward(Entry item) {
            stub.countWebhookEndpoints(CountWebhookEndpointsRequest.newBuilder()
                    .setFilter(CountWebhookEndpointsRequest.Filter.newBuilder().setQuery(item.currencyCode()))
                    .setOrderBy(item.loanId())
                    .build());
        }
    }

    /** Writes items to acme.customers.v1.PreferenceValidationService. */
    static final class PreferenceValidationHandoff implements Handoff {
        private final PreferenceValidationServiceGrpc.PreferenceValidationServiceBlockingStub stub;

        PreferenceValidationHandoff(ChannelRegistry channels) {
            this.stub = PreferenceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceValidationService"));
        }

        @Override
        public void forward(Entry item) {
            stub.previewPreference(PreviewPreferenceRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setName(item.currencyCode()))
                    .setPreferenceId(item.loanId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LoanCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanCalculationService"));
        var found = source.calculateLoan(CalculateLoanRequest.newBuilder().setLoanId("current-backfill-loan-id").build());
        Entry item = new Entry(found.getLoan().getLoanId(), found.getBreakdown().getCurrencyCode());
        Map<String, Handoff> registry = Map.of(
                "webhook-endpoint-query", new WebhookEndpointQueryHandoff(channels),
                "preference-validation", new PreferenceValidationHandoff(channels));
        Handoff handoff = registry.get(System.getenv("BACKFILL_LOAN_ID_TARGET"));
        if (handoff == null) {
            return;
        }
        handoff.forward(item);
    }
}
