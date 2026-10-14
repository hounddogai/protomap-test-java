package com.acme.finance.ops.leasingpublisher;

import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ExplainPolicyCalculationRequest;
import com.acme.insurance.v1.PolicyCalculationServiceGrpc;
import com.acme.tours.v1.FindToursRequest;
import com.acme.tours.v1.TourQueryServiceGrpc;
import com.acme.treasury.v1.FxHedgeReportingServiceGrpc;
import com.acme.treasury.v1.ListFxHedgeReportsRequest;
import java.util.Map;

/** Reads acme.insurance.v1.PolicyCalculationService/ExplainPolicyCalculation and hands what it keeps to the destination of its kind. */
final class ForwardPolicyCalculationMessage {
    private ForwardPolicyCalculationMessage() {}

    /** What the job keeps of each ExplainPolicyCalculation response. */
    record Extract(String message, String referenceId, String resultMessage) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void apply(Extract snapshot);
    }

    /** Hands snapshots to acme.tours.v1.TourQueryService. */
    static final class TourQueryDestination implements Destination {
        private final TourQueryServiceGrpc.TourQueryServiceBlockingStub stub;

        TourQueryDestination(ChannelRegistry channels) {
            this.stub = TourQueryServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourQueryService"));
        }

        @Override
        public void apply(Extract snapshot) {
            stub.findTours(FindToursRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.referenceId()))
                    .setFilter(FindToursRequest.Filter.newBuilder().setRegion(snapshot.message()))
                    .setOrderBy(snapshot.resultMessage())
                    .build());
        }
    }

    /** Passes snapshots to acme.treasury.v1.FxHedgeReportingService. */
    static final class FxHedgeReportingDestination implements Destination {
        private final FxHedgeReportingServiceGrpc.FxHedgeReportingServiceBlockingStub stub;

        FxHedgeReportingDestination(ChannelRegistry channels) {
            this.stub = FxHedgeReportingServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeReportingService"));
        }

        @Override
        public void apply(Extract snapshot) {
            stub.listFxHedgeReports(ListFxHedgeReportsRequest.newBuilder()
                    .setOrderBy(snapshot.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyCalculationService"));
        var response = reader.explainPolicyCalculation(ExplainPolicyCalculationRequest.newBuilder().setReason("default-forward-policy-calculation-message").build());
        Extract snapshot = new Extract(
                response.getOutcome().getMessage(),
                response.getOutcome().getReferenceId(),
                response.getResult().getMessage());
        routeForwardPolicyCalculationMessage("fx-hedge-reporting", snapshot, Map.of(
                "tour-query", new TourQueryDestination(channels),
                "fx-hedge-reporting", new FxHedgeReportingDestination(channels)));
    }

    /** Hands a snapshot to the destination registered for its kind. */
    static void routeForwardPolicyCalculationMessage(String kind, Extract snapshot, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.apply(snapshot);
    }
}
