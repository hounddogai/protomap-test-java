package com.acme.finance.ops.investorauditor;

import com.acme.benefits.v1.BenefitPlanQueryServiceGrpc;
import com.acme.benefits.v1.BrowseBenefitPlansRequest;
import com.acme.customers.v1.CustomerCalculationServiceGrpc;
import com.acme.customers.v1.ExplainCustomerCalculationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.FetchRfqReportRequest;
import com.acme.procurement.v1.RfqReportingServiceGrpc;
import com.acme.treasury.v1.FetchLiquidityForecastReportRequest;
import com.acme.treasury.v1.LiquidityForecastReportingServiceGrpc;
import java.util.List;

/** Reads acme.customers.v1.CustomerCalculationService/ExplainCustomerCalculation and hands what it keeps to the destination of its kind. */
final class ForwardCustomerCalculationMessage {
    private ForwardCustomerCalculationMessage() {}

    /** What the job keeps of each ExplainCustomerCalculation response. */
    record Snapshot(String message, String outcomeMessage, String referenceId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void send(Snapshot entry);
    }

    /** Writes entries to acme.benefits.v1.BenefitPlanQueryService. */
    static final class BenefitPlanQueryDestination implements Destination {
        private final BenefitPlanQueryServiceGrpc.BenefitPlanQueryServiceBlockingStub stub;

        BenefitPlanQueryDestination(ChannelRegistry channels) {
            this.stub = BenefitPlanQueryServiceGrpc.newBlockingStub(channels.lookup("acme.benefits.v1.BenefitPlanQueryService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.browseBenefitPlans(BrowseBenefitPlansRequest.newBuilder()
                    .setOrderBy(entry.outcomeMessage())
                    .setFilter(BrowseBenefitPlansRequest.Filter.newBuilder().setRegion(entry.message()).setQuery(entry.referenceId()))
                    .build());
        }
    }

    /** Hands entries to acme.procurement.v1.RfqReportingService. */
    static final class RfqReportingDestination implements Destination {
        private final RfqReportingServiceGrpc.RfqReportingServiceBlockingStub stub;

        RfqReportingDestination(ChannelRegistry channels) {
            this.stub = RfqReportingServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqReportingService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.fetchRfqReport(FetchRfqReportRequest.newBuilder().setRfqId(entry.outcomeMessage()).build());
        }
    }

    /** Hands entries to acme.treasury.v1.LiquidityForecastReportingService. */
    static final class LiquidityForecastReportingDestination implements Destination {
        private final LiquidityForecastReportingServiceGrpc.LiquidityForecastReportingServiceBlockingStub stub;

        LiquidityForecastReportingDestination(ChannelRegistry channels) {
            this.stub = LiquidityForecastReportingServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastReportingService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.fetchLiquidityForecastReport(FetchLiquidityForecastReportRequest.newBuilder()
                    .setLiquidityForecastId(entry.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CustomerCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerCalculationService"));
        var found = source.explainCustomerCalculation(ExplainCustomerCalculationRequest.newBuilder().setReason("primary-forward-customer-calculation-message").build());
        Snapshot entry = new Snapshot(
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getOutcome().getMessage()),
                found.getOutcome().getReferenceId());
        for (Destination destination : List.of(
                new BenefitPlanQueryDestination(channels),
                new RfqReportingDestination(channels),
                new LiquidityForecastReportingDestination(channels))) {
            destination.send(entry);
        }
    }
}
