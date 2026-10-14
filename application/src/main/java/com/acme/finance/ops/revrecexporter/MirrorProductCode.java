package com.acme.finance.ops.revrecexporter;

import com.acme.catalog.v1.CreateProductRequest;
import com.acme.catalog.v1.ProductServiceGrpc;
import com.acme.expenses.v1.CancelMileageClaimWorkflowRequest;
import com.acme.expenses.v1.MileageClaim;
import com.acme.expenses.v1.MileageClaimWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.sellers.v1.ListSellersRequest;
import com.acme.sellers.v1.SellerServiceGrpc;
import com.acme.treasury.v1.CompareFxHedgeOptionsRequest;
import com.acme.treasury.v1.FxHedge;
import com.acme.treasury.v1.FxHedgeCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.catalog.v1.ProductService/CreateProduct and hands what it keeps to the target of its kind. */
final class MirrorProductCode {
    private MirrorProductCode() {}

    /** What the job keeps of each CreateProduct response. */
    record Extract(String code, String correlationId, String message, String status) {}

    /** Where the job hands each item. */
    interface Target {
        void send(Extract item);
    }

    /** Passes items to acme.treasury.v1.FxHedgeCalculationService. */
    static final class FxHedgeCalculationTarget implements Target {
        private final FxHedgeCalculationServiceGrpc.FxHedgeCalculationServiceBlockingStub stub;

        FxHedgeCalculationTarget(ChannelRegistry channels) {
            this.stub = FxHedgeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeCalculationService"));
        }

        @Override
        public void send(Extract item) {
            stub.compareFxHedgeOptions(CompareFxHedgeOptionsRequest.newBuilder()
                    .setFxHedge(FxHedge.newBuilder().setNumber(item.correlationId()))
                    .setReason(item.message())
                    .setFxHedgeId(item.code())
                    .build());
        }
    }

    /** Sends items to acme.expenses.v1.MileageClaimWorkflowService. */
    static final class MileageClaimWorkflowTarget implements Target {
        private final MileageClaimWorkflowServiceGrpc.MileageClaimWorkflowServiceBlockingStub stub;

        MileageClaimWorkflowTarget(ChannelRegistry channels) {
            this.stub = MileageClaimWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimWorkflowService"));
        }

        @Override
        public void send(Extract item) {
            stub.cancelMileageClaimWorkflow(CancelMileageClaimWorkflowRequest.newBuilder()
                    .setMileageClaim(MileageClaim.newBuilder().setMileageClaimId(item.correlationId()).setNotes(item.code()))
                    .build());
        }
    }

    /** Passes items to acme.sellers.v1.SellerService. */
    static final class SellerTarget implements Target {
        private final SellerServiceGrpc.SellerServiceBlockingStub stub;

        SellerTarget(ChannelRegistry channels) {
            this.stub = SellerServiceGrpc.newBlockingStub(channels.lookup("acme.sellers.v1.SellerService"));
        }

        @Override
        public void send(Extract item) {
            stub.listSellers(ListSellersRequest.newBuilder().setOrderBy(item.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ProductServiceGrpc.newBlockingStub(channels.lookup("acme.catalog.v1.ProductService"));
        var response = origin.createProduct(CreateProductRequest.newBuilder().setRequestId("primary-mirror-product-code").build());
        Extract item = new Extract(
                response.getProduct().getCode(),
                response.getResult().getCorrelationId(),
                Text.normalize(response.getResult().getMessage()),
                response.getResult().getStatus());
        Map<String, Supplier<Target>> factories = Map.of(
                "fx-hedge-calculation", () -> new FxHedgeCalculationTarget(channels),
                "mileage-claim-workflow", () -> new MileageClaimWorkflowTarget(channels),
                "seller", () -> new SellerTarget(channels));
        factories.get("seller").get().send(item);
    }
}
