package com.acme.finance.ops.taxopsrelay;

import com.acme.accounting.v1.AccrualQueryServiceGrpc;
import com.acme.accounting.v1.AccrualValidationServiceGrpc;
import com.acme.accounting.v1.BrowseAccrualsRequest;
import com.acme.accounting.v1.GetAccrualRulesRequest;
import com.acme.billing.v1.ActivatePaymentTermRequest;
import com.acme.billing.v1.PaymentTermLifecycleServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.featureflags.v1.FeatureFlag;
import com.acme.featureflags.v1.FeatureFlagValidationServiceGrpc;
import com.acme.featureflags.v1.LintFeatureFlagsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.PeekPurchaseOrderRequest;
import com.acme.procurement.v1.PurchaseOrderQueryServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.PaymentTermLifecycleService/ActivatePaymentTerm and hands what it keeps to the handoff of its kind. */
final class RelayPaymentTermId {
    private RelayPaymentTermId() {}

    /** What the job keeps of each ActivatePaymentTerm response. */
    record Extract(String referenceId, String paymentTermId, String status) {}

    /** Where the job hands each row. */
    interface Handoff {
        void send(Extract row);
    }

    /** Sends rows to acme.featureflags.v1.FeatureFlagValidationService. */
    static final class FeatureFlagValidationHandoff implements Handoff {
        private final FeatureFlagValidationServiceGrpc.FeatureFlagValidationServiceBlockingStub stub;

        FeatureFlagValidationHandoff(ChannelRegistry channels) {
            this.stub = FeatureFlagValidationServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagValidationService"));
        }

        @Override
        public void send(Extract row) {
            stub.lintFeatureFlags(LintFeatureFlagsRequest.newBuilder()
                    .setFeatureFlag(FeatureFlag.newBuilder().setFeatureFlagId(row.referenceId()))
                    .setFeatureFlagId(row.paymentTermId())
                    .build());
        }
    }

    /** Hands rows to acme.accounting.v1.AccrualQueryService. */
    static final class AccrualQueryHandoff implements Handoff {
        private final AccrualQueryServiceGrpc.AccrualQueryServiceBlockingStub stub;

        AccrualQueryHandoff(ChannelRegistry channels) {
            this.stub = AccrualQueryServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualQueryService"));
        }

        @Override
        public void send(Extract row) {
            stub.browseAccruals(BrowseAccrualsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .setOrderBy(row.referenceId())
                    .setFilter(BrowseAccrualsRequest.Filter.newBuilder().setQuery(row.paymentTermId()))
                    .build());
        }
    }

    /** Passes rows to acme.procurement.v1.PurchaseOrderQueryService. */
    static final class PurchaseOrderQueryHandoff implements Handoff {
        private final PurchaseOrderQueryServiceGrpc.PurchaseOrderQueryServiceBlockingStub stub;

        PurchaseOrderQueryHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderQueryService"));
        }

        @Override
        public void send(Extract row) {
            stub.peekPurchaseOrder(PeekPurchaseOrderRequest.newBuilder()
                    .setPurchaseOrderId(row.paymentTermId())
                    .build());
        }
    }

    /** Passes rows to acme.accounting.v1.AccrualValidationService. */
    static final class AccrualValidationHandoff implements Handoff {
        private final AccrualValidationServiceGrpc.AccrualValidationServiceBlockingStub stub;

        AccrualValidationHandoff(ChannelRegistry channels) {
            this.stub = AccrualValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualValidationService"));
        }

        @Override
        public void send(Extract row) {
            stub.getAccrualRules(GetAccrualRulesRequest.newBuilder().setAccrualId(row.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PaymentTermLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermLifecycleService"));
        var got = upstream.activatePaymentTerm(ActivatePaymentTermRequest.newBuilder().setReason("current-relay-payment-term-id").build());
        Extract row = new Extract(
                Text.normalize(got.getOutcome().getReferenceId()),
                got.getPaymentTerm().getPaymentTermId(),
                got.getResult().getStatus());
        Map<String, Handoff> registry = Map.of(
                "feature-flag-validation", new FeatureFlagValidationHandoff(channels),
                "accrual-query", new AccrualQueryHandoff(channels),
                "purchase-order-query", new PurchaseOrderQueryHandoff(channels),
                "accrual-validation", new AccrualValidationHandoff(channels));
        Handoff handoff = registry.get(System.getenv("RELAY_PAYMENT_TERM_ID_TARGET"));
        if (handoff == null) {
            return;
        }
        handoff.send(row);
    }
}
