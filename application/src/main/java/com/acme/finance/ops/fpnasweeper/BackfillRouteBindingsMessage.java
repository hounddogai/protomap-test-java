package com.acme.finance.ops.fpnasweeper;

import com.acme.billing.v1.DunningLifecycleServiceGrpc;
import com.acme.billing.v1.ReinstateDunningRequest;
import com.acme.edgegateway.v1.RouteBindingQueryServiceGrpc;
import com.acme.edgegateway.v1.SummarizeRouteBindingsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CancelCollateralWorkflowRequest;
import com.acme.lending.v1.CollateralWorkflowServiceGrpc;

/** Reads acme.edgegateway.v1.RouteBindingQueryService/SummarizeRouteBindings and hands what it keeps to the destination of its kind. */
final class BackfillRouteBindingsMessage {
    private BackfillRouteBindingsMessage() {}

    /** What the job keeps of each SummarizeRouteBindings response. */
    record Extract(String message, String downloadUri, String correlationId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Destination {
        final void deliver(Extract entry) {
            System.out.println("handing off " + entry.message());
            perform(entry);
        }

        protected abstract void perform(Extract entry);
    }

    /** Passes entries to acme.billing.v1.DunningLifecycleService. */
    static final class DunningLifecycleDestination extends Destination {
        private final DunningLifecycleServiceGrpc.DunningLifecycleServiceBlockingStub stub;

        DunningLifecycleDestination(ChannelRegistry channels) {
            this.stub = DunningLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningLifecycleService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.reinstateDunning(ReinstateDunningRequest.newBuilder()
                    .setDunningId(entry.correlationId())
                    .setDetails(ReinstateDunningRequest.Details.newBuilder().setReasonCode(entry.message()))
                    .setReason(entry.downloadUri())
                    .build());
        }
    }

    /** Passes entries to acme.lending.v1.CollateralWorkflowService. */
    static final class CollateralWorkflowDestination extends Destination {
        private final CollateralWorkflowServiceGrpc.CollateralWorkflowServiceBlockingStub stub;

        CollateralWorkflowDestination(ChannelRegistry channels) {
            this.stub = CollateralWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralWorkflowService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.cancelCollateralWorkflow(CancelCollateralWorkflowRequest.newBuilder()
                    .setCollateralId(entry.downloadUri())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = RouteBindingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingQueryService"));
        var got = origin.summarizeRouteBindings(SummarizeRouteBindingsRequest.newBuilder().setRouteBindingId("current-backfill-route-bindings-message").build());
        Extract entry = new Extract(
                Text.normalize(got.getResult().getMessage()),
                Text.normalize(got.getDownloadUri()),
                got.getResult().getCorrelationId());
        Destination destination = new CollateralWorkflowDestination(channels);
        destination.deliver(entry);
    }
}
