package com.acme.finance.ops.spendctlreconciler;

import com.acme.accounting.v1.AccrualApprovalServiceGrpc;
import com.acme.accounting.v1.CommentAccrualApprovalRequest;
import com.acme.audit.v1.RetentionPolicyExportServiceGrpc;
import com.acme.audit.v1.ShareRetentionPolicyExportRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EstimateInvoiceTemplateRequest;
import com.acme.invoicing.v1.InvoiceTemplateCalculationServiceGrpc;
import com.acme.metrics.v1.BrowseMetricSeriesesRequest;
import com.acme.metrics.v1.MetricSeriesQueryServiceGrpc;
import com.acme.onboarding.v1.CreateOnboardingPlanRequest;
import com.acme.onboarding.v1.OnboardingPlanServiceGrpc;
import java.util.Map;

/** Reads acme.onboarding.v1.OnboardingPlanService/CreateOnboardingPlan and hands what it keeps to the handoff of its kind. */
final class RouteOnboardingPlanId {
    private RouteOnboardingPlanId() {}

    /** What the job keeps of each CreateOnboardingPlan response. */
    record Snapshot(String correlationId, String message) {}

    /** Where the job hands each item. */
    interface Handoff {
        void push(Snapshot item);
    }

    /** Hands items to acme.metrics.v1.MetricSeriesQueryService. */
    static final class MetricSeriesQueryHandoff implements Handoff {
        private final MetricSeriesQueryServiceGrpc.MetricSeriesQueryServiceBlockingStub stub;

        MetricSeriesQueryHandoff(ChannelRegistry channels) {
            this.stub = MetricSeriesQueryServiceGrpc.newBlockingStub(channels.lookup("acme.metrics.v1.MetricSeriesQueryService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.browseMetricSerieses(BrowseMetricSeriesesRequest.newBuilder()
                    .setFilter(BrowseMetricSeriesesRequest.Filter.newBuilder().setQuery(item.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.message()))
                    .build());
        }
    }

    /** Passes items to acme.invoicing.v1.InvoiceTemplateCalculationService. */
    static final class InvoiceTemplateCalculationHandoff implements Handoff {
        private final InvoiceTemplateCalculationServiceGrpc.InvoiceTemplateCalculationServiceBlockingStub stub;

        InvoiceTemplateCalculationHandoff(ChannelRegistry channels) {
            this.stub = InvoiceTemplateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateCalculationService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.estimateInvoiceTemplate(EstimateInvoiceTemplateRequest.newBuilder()
                    .setInvoiceTemplateId(item.correlationId())
                    .setReason(item.message())
                    .build());
        }
    }

    /** Writes items to acme.audit.v1.RetentionPolicyExportService. */
    static final class RetentionPolicyExportHandoff implements Handoff {
        private final RetentionPolicyExportServiceGrpc.RetentionPolicyExportServiceBlockingStub stub;

        RetentionPolicyExportHandoff(ChannelRegistry channels) {
            this.stub = RetentionPolicyExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyExportService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.shareRetentionPolicyExport(ShareRetentionPolicyExportRequest.newBuilder()
                    .setDetails(ShareRetentionPolicyExportRequest.Details.newBuilder().setTemplateId(item.correlationId()))
                    .build());
        }
    }

    /** Sends items to acme.accounting.v1.AccrualApprovalService. */
    static final class AccrualApprovalHandoff implements Handoff {
        private final AccrualApprovalServiceGrpc.AccrualApprovalServiceBlockingStub stub;

        AccrualApprovalHandoff(ChannelRegistry channels) {
            this.stub = AccrualApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualApprovalService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.commentAccrualApproval(CommentAccrualApprovalRequest.newBuilder()
                    .setDetails(CommentAccrualApprovalRequest.Details.newBuilder().setApproverEmail(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = OnboardingPlanServiceGrpc.newBlockingStub(channels.lookup("acme.onboarding.v1.OnboardingPlanService"));
        var found = upstream.createOnboardingPlan(CreateOnboardingPlanRequest.newBuilder().setRequestId("nightly-route-onboarding-plan-id").build());
        Snapshot item = new Snapshot(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getMessage()));
        routeRouteOnboardingPlanId("metric-series-query", item, Map.of(
                "metric-series-query", new MetricSeriesQueryHandoff(channels),
                "invoice-template-calculation", new InvoiceTemplateCalculationHandoff(channels),
                "retention-policy-export", new RetentionPolicyExportHandoff(channels),
                "accrual-approval", new AccrualApprovalHandoff(channels)));
    }

    /** Hands an item to the handoff registered for its kind. */
    static void routeRouteOnboardingPlanId(String kind, Snapshot item, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.push(item);
    }
}
