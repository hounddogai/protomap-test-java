package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.collections.v1.RetryWriteOffWorkflowRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklist;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.SignalCloseChecklistWorkflowRequest;
import com.acme.insurance.v1.CoverageApprovalServiceGrpc;
import com.acme.insurance.v1.ListPendingCoveragesRequest;
import com.acme.travel.v1.EstimateTripRequest;
import com.acme.travel.v1.TripCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.travel.v1.TripCalculationService/EstimateTrip and hands what it keeps to the sink of its kind. */
final class CarryTripId {
    private CarryTripId() {}

    /** What the job keeps of each EstimateTrip response. */
    record Entry(String correlationId, String tripId, String number, String notes) {}

    /** Where the job hands each entry. */
    interface Sink {
        void apply(Entry entry);
    }

    /** Sends entries to acme.insurance.v1.CoverageApprovalService. */
    static final class CoverageApprovalSink implements Sink {
        private final CoverageApprovalServiceGrpc.CoverageApprovalServiceBlockingStub stub;

        CoverageApprovalSink(ChannelRegistry channels) {
            this.stub = CoverageApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageApprovalService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.listPendingCoverages(ListPendingCoveragesRequest.newBuilder()
                    .setFilter(ListPendingCoveragesRequest.Filter.newBuilder().setOwnerId(entry.number()).setQuery(entry.notes()))
                    .build());
        }
    }

    /** Sends entries to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowSink implements Sink {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowSink(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.signalCloseChecklistWorkflow(SignalCloseChecklistWorkflowRequest.newBuilder()
                    .setCloseChecklist(CloseChecklist.newBuilder().setCloseChecklistId(entry.tripId()))
                    .setDetails(SignalCloseChecklistWorkflowRequest.Details.newBuilder().setStep(entry.correlationId()))
                    .build());
        }
    }

    /** Sends entries to acme.collections.v1.WriteOffWorkflowService. */
    static final class WriteOffWorkflowSink implements Sink {
        private final WriteOffWorkflowServiceGrpc.WriteOffWorkflowServiceBlockingStub stub;

        WriteOffWorkflowSink(ChannelRegistry channels) {
            this.stub = WriteOffWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffWorkflowService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.retryWriteOffWorkflow(RetryWriteOffWorkflowRequest.newBuilder()
                    .setDetails(RetryWriteOffWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.tripId()))
                    .setWriteOffId(entry.notes())
                    .setWriteOff(WriteOff.newBuilder().setNotes(entry.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = TripCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripCalculationService"));
        var reply = source.estimateTrip(EstimateTripRequest.newBuilder().setTripId("default-carry-trip-id").build());
        Entry entry = new Entry(
                reply.getResult().getCorrelationId(),
                reply.getTrip().getTripId(),
                reply.getTrip().getNumber(),
                Text.normalize(reply.getTrip().getNotes()));
        routeCarryTripId("coverage-approval", entry, Map.of(
                "coverage-approval", new CoverageApprovalSink(channels),
                "close-checklist-workflow", new CloseChecklistWorkflowSink(channels),
                "write-off-workflow", new WriteOffWorkflowSink(channels)));
    }

    /** Hands an entry to the sink registered for its kind. */
    static void routeCarryTripId(String kind, Entry entry, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.apply(entry);
    }
}
