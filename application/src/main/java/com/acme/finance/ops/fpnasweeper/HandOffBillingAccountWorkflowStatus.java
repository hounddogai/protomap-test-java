package com.acme.finance.ops.fpnasweeper;

import com.acme.analytics.v1.AnalyticsEvent;
import com.acme.analytics.v1.AnalyticsEventServiceGrpc;
import com.acme.analytics.v1.UpdateAnalyticsEventRequest;
import com.acme.billing.v1.BillingAccountWorkflowServiceGrpc;
import com.acme.billing.v1.ResumeBillingAccountWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.tours.v1.CreateTourRequest;
import com.acme.tours.v1.Tour;
import com.acme.tours.v1.TourServiceGrpc;
import java.util.List;

/** Reads acme.billing.v1.BillingAccountWorkflowService/ResumeBillingAccountWorkflow and hands what it keeps to the destination of its kind. */
final class HandOffBillingAccountWorkflowStatus {
    private HandOffBillingAccountWorkflowStatus() {}

    /** What the job keeps of each ResumeBillingAccountWorkflow response. */
    record Fields(String status, String message, String referenceId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void write(Fields snapshot);
    }

    /** Passes snapshots to acme.analytics.v1.AnalyticsEventService. */
    static final class AnalyticsEventDestination implements Destination {
        private final AnalyticsEventServiceGrpc.AnalyticsEventServiceBlockingStub stub;

        AnalyticsEventDestination(ChannelRegistry channels) {
            this.stub = AnalyticsEventServiceGrpc.newBlockingStub(channels.lookup("acme.analytics.v1.AnalyticsEventService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.updateAnalyticsEvent(UpdateAnalyticsEventRequest.newBuilder()
                    .setAnalyticsEvent(AnalyticsEvent.newBuilder().setKind(snapshot.referenceId()).setAnalyticsEventId(snapshot.message()))
                    .build());
        }
    }

    /** Passes snapshots to acme.tours.v1.TourService. */
    static final class TourDestination implements Destination {
        private final TourServiceGrpc.TourServiceBlockingStub stub;

        TourDestination(ChannelRegistry channels) {
            this.stub = TourServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.createTour(CreateTourRequest.newBuilder()
                    .setTour(Tour.newBuilder().setTitle(snapshot.message()).setTourId(snapshot.referenceId()))
                    .setRequestId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BillingAccountWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountWorkflowService"));
        var response = upstream.resumeBillingAccountWorkflow(ResumeBillingAccountWorkflowRequest.newBuilder().setReason("current-hand-off-billing-account-workflow-status").build());
        Fields snapshot = new Fields(
                response.getOutcome().getStatus(),
                response.getResult().getMessage(),
                Text.normalize(response.getOutcome().getReferenceId()));
        for (Destination destination : List.of(
                new AnalyticsEventDestination(channels),
                new TourDestination(channels))) {
            destination.write(snapshot);
        }
    }
}
