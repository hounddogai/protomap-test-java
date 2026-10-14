package com.acme.finance.ops.fpnareplicator;

import com.acme.careplans.v1.CarePlanCalculationServiceGrpc;
import com.acme.careplans.v1.GetCarePlanRatesRequest;
import com.acme.common.v1.PageRequest;
import com.acme.documents.v1.DocumentServiceGrpc;
import com.acme.documents.v1.ListDocumentsRequest;
import com.acme.edgegateway.v1.BrowseRouteBindingsRequest;
import com.acme.edgegateway.v1.RouteBindingQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.RetrySupplierRatingWorkflowRequest;
import com.acme.suppliers.v1.SupplierRatingWorkflowServiceGrpc;

/** Reads acme.edgegateway.v1.RouteBindingQueryService/BrowseRouteBindings and hands what it keeps to the target of its kind. */
final class ReplayRouteBindingsStatus {
    private ReplayRouteBindingsStatus() {}

    /** What the job keeps of each BrowseRouteBindings response. */
    record Snapshot(String status, String nextPageToken, String message) {}

    /** Hands each entry on, after noting it. */
    abstract static class Target {
        final void forward(Snapshot entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Snapshot entry);
    }

    /** Sends entries to acme.careplans.v1.CarePlanCalculationService. */
    static final class CarePlanCalculationTarget extends Target {
        private final CarePlanCalculationServiceGrpc.CarePlanCalculationServiceBlockingStub stub;

        CarePlanCalculationTarget(ChannelRegistry channels) {
            this.stub = CarePlanCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanCalculationService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.getCarePlanRates(GetCarePlanRatesRequest.newBuilder().setCarePlanId(entry.message()).build());
        }
    }

    /** Writes entries to acme.documents.v1.DocumentService. */
    static final class DocumentTarget extends Target {
        private final DocumentServiceGrpc.DocumentServiceBlockingStub stub;

        DocumentTarget(ChannelRegistry channels) {
            this.stub = DocumentServiceGrpc.newBlockingStub(channels.lookup("acme.documents.v1.DocumentService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.listDocuments(ListDocumentsRequest.newBuilder()
                    .setFilter(ListDocumentsRequest.Filter.newBuilder().setRegion(entry.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.nextPageToken()))
                    .build());
        }
    }

    /** Sends entries to acme.suppliers.v1.SupplierRatingWorkflowService. */
    static final class SupplierRatingWorkflowTarget extends Target {
        private final SupplierRatingWorkflowServiceGrpc.SupplierRatingWorkflowServiceBlockingStub stub;

        SupplierRatingWorkflowTarget(ChannelRegistry channels) {
            this.stub = SupplierRatingWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingWorkflowService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.retrySupplierRatingWorkflow(RetrySupplierRatingWorkflowRequest.newBuilder()
                    .setReason(entry.message())
                    .setSupplierRatingId(entry.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RouteBindingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingQueryService"));
        var reply = source.browseRouteBindings(BrowseRouteBindingsRequest.newBuilder().setOrderBy("nightly-replay-route-bindings-status").build());
        Snapshot entry = new Snapshot(
                reply.getResult().getStatus(),
                Text.normalize(reply.getPageInfo().getNextPageToken()),
                reply.getResult().getMessage());
        Target target = new CarePlanCalculationTarget(channels);
        target.forward(entry);
    }
}
