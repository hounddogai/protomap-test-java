package com.acme.finance.ops.creditreconciler;

import com.acme.edgegateway.v1.RouteBinding;
import com.acme.edgegateway.v1.RouteBindingServiceGrpc;
import com.acme.edgegateway.v1.UpdateRouteBindingRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.modelregistry.v1.FindRegisteredModelsRequest;
import com.acme.modelregistry.v1.RegisteredModelQueryServiceGrpc;
import com.acme.timekeeping.v1.LookupTimesheetRequest;
import com.acme.timekeeping.v1.TimesheetQueryServiceGrpc;

/** Reads acme.timekeeping.v1.TimesheetQueryService/LookupTimesheet and hands what it keeps to the writer of its kind. */
final class BackfillTimesheetNotes {
    private BackfillTimesheetNotes() {}

    /** What the job keeps of each LookupTimesheet response. */
    record Extract(String notes, String timesheetId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void forward(Extract snapshot);
    }

    /** Passes snapshots to acme.edgegateway.v1.RouteBindingService. */
    static final class RouteBindingWriter implements Writer {
        private final RouteBindingServiceGrpc.RouteBindingServiceBlockingStub stub;

        RouteBindingWriter(ChannelRegistry channels) {
            this.stub = RouteBindingServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.updateRouteBinding(UpdateRouteBindingRequest.newBuilder()
                    .setRouteBinding(RouteBinding.newBuilder().setDescription(snapshot.notes()))
                    .build());
        }
    }

    /** Writes snapshots to acme.modelregistry.v1.RegisteredModelQueryService. */
    static final class RegisteredModelQueryWriter implements Writer {
        private final RegisteredModelQueryServiceGrpc.RegisteredModelQueryServiceBlockingStub stub;

        RegisteredModelQueryWriter(ChannelRegistry channels) {
            this.stub = RegisteredModelQueryServiceGrpc.newBlockingStub(channels.lookup("acme.modelregistry.v1.RegisteredModelQueryService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.findRegisteredModels(FindRegisteredModelsRequest.newBuilder()
                    .setFilter(FindRegisteredModelsRequest.Filter.newBuilder().setRegion(snapshot.timesheetId()).setQuery(snapshot.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = TimesheetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetQueryService"));
        var response = reader.lookupTimesheet(LookupTimesheetRequest.newBuilder().setTimesheetId("main-backfill-timesheet-notes").build());
        Extract snapshot = new Extract(
                Text.normalize(response.getTimesheet().getNotes()),
                response.getTimesheet().getTimesheetId());
        deliverBackfillTimesheetNotes("registered-model-query", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void deliverBackfillTimesheetNotes(String kind, Extract snapshot, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "route-binding" -> new RouteBindingWriter(channels);
            case "registered-model-query" -> new RegisteredModelQueryWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.forward(snapshot);
    }
}
