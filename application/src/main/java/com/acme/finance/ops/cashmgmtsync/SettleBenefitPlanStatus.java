package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.FindFixedAssetsRequest;
import com.acme.assets.v1.FixedAssetQueryServiceGrpc;
import com.acme.benefits.v1.BenefitPlanQueryServiceGrpc;
import com.acme.benefits.v1.PeekBenefitPlanRequest;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CustomerSegmentApprovalServiceGrpc;
import com.acme.customers.v1.ListPendingCustomerSegmentsRequest;
import com.acme.expenses.v1.ExpenseReportServiceGrpc;
import com.acme.expenses.v1.ListExpenseReportsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.webhooks.v1.PeekWebhookEndpointRequest;
import com.acme.webhooks.v1.WebhookEndpointQueryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.benefits.v1.BenefitPlanQueryService/PeekBenefitPlan and hands what it keeps to the sink of its kind. */
final class SettleBenefitPlanStatus {
    private SettleBenefitPlanStatus() {}

    /** What the job keeps of each PeekBenefitPlan response. */
    record Row(String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void push(Row snapshot);
    }

    /** Writes snapshots to acme.customers.v1.CustomerSegmentApprovalService. */
    static final class CustomerSegmentApprovalSink implements Sink {
        private final CustomerSegmentApprovalServiceGrpc.CustomerSegmentApprovalServiceBlockingStub stub;

        CustomerSegmentApprovalSink(ChannelRegistry channels) {
            this.stub = CustomerSegmentApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentApprovalService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.listPendingCustomerSegments(ListPendingCustomerSegmentsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .setOrderBy(snapshot.correlationId())
                    .build());
        }
    }

    /** Writes snapshots to acme.assets.v1.FixedAssetQueryService. */
    static final class FixedAssetQuerySink implements Sink {
        private final FixedAssetQueryServiceGrpc.FixedAssetQueryServiceBlockingStub stub;

        FixedAssetQuerySink(ChannelRegistry channels) {
            this.stub = FixedAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetQueryService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.findFixedAssets(FindFixedAssetsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.expenses.v1.ExpenseReportService. */
    static final class ExpenseReportSink implements Sink {
        private final ExpenseReportServiceGrpc.ExpenseReportServiceBlockingStub stub;

        ExpenseReportSink(ChannelRegistry channels) {
            this.stub = ExpenseReportServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.listExpenseReports(ListExpenseReportsRequest.newBuilder()
                    .setFilter(ListExpenseReportsRequest.Filter.newBuilder().setOwnerId(snapshot.status()).setQuery(snapshot.correlationId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.webhooks.v1.WebhookEndpointQueryService. */
    static final class WebhookEndpointQuerySink implements Sink {
        private final WebhookEndpointQueryServiceGrpc.WebhookEndpointQueryServiceBlockingStub stub;

        WebhookEndpointQuerySink(ChannelRegistry channels) {
            this.stub = WebhookEndpointQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webhooks.v1.WebhookEndpointQueryService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.peekWebhookEndpoint(PeekWebhookEndpointRequest.newBuilder()
                    .setWebhookEndpointId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = BenefitPlanQueryServiceGrpc.newBlockingStub(channels.lookup("acme.benefits.v1.BenefitPlanQueryService"));
        var found = reader.peekBenefitPlan(PeekBenefitPlanRequest.newBuilder().setBenefitPlanId("live-settle-benefit-plan-status").build());
        Row snapshot = new Row(Text.normalize(found.getResult().getStatus()), found.getResult().getCorrelationId());
        Map<String, Supplier<Sink>> factories = Map.of(
                "customer-segment-approval", () -> new CustomerSegmentApprovalSink(channels),
                "fixed-asset-query", () -> new FixedAssetQuerySink(channels),
                "expense-report", () -> new ExpenseReportSink(channels),
                "webhook-endpoint-query", () -> new WebhookEndpointQuerySink(channels));
        factories.get("fixed-asset-query").get().push(snapshot);
    }
}
