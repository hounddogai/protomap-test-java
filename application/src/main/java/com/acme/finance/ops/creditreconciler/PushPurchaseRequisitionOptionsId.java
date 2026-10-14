package com.acme.finance.ops.creditreconciler;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fulfillment.v1.CountFulfillmentsRequest;
import com.acme.fulfillment.v1.FulfillmentQueryServiceGrpc;
import com.acme.procurement.v1.ComparePurchaseRequisitionOptionsRequest;
import com.acme.procurement.v1.PurchaseRequisitionCalculationServiceGrpc;
import com.acme.risk.v1.ExposureValidationServiceGrpc;
import com.acme.risk.v1.NormalizeExposureRequest;
import java.util.List;

/** Reads acme.procurement.v1.PurchaseRequisitionCalculationService/ComparePurchaseRequisitionOptions and hands what it keeps to the destination of its kind. */
final class PushPurchaseRequisitionOptionsId {
    private PushPurchaseRequisitionOptionsId() {}

    /** What the job keeps of each ComparePurchaseRequisitionOptions response. */
    record Fields(String correlationId, String currencyCode, String number, String notes) {}

    /** Where the job hands each row. */
    interface Destination {
        void apply(Fields row);
    }

    /** Sends rows to acme.fulfillment.v1.FulfillmentQueryService. */
    static final class FulfillmentQueryDestination implements Destination {
        private final FulfillmentQueryServiceGrpc.FulfillmentQueryServiceBlockingStub stub;

        FulfillmentQueryDestination(ChannelRegistry channels) {
            this.stub = FulfillmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fulfillment.v1.FulfillmentQueryService"));
        }

        @Override
        public void apply(Fields row) {
            stub.countFulfillments(CountFulfillmentsRequest.newBuilder()
                    .setFilter(CountFulfillmentsRequest.Filter.newBuilder().setQuery(row.currencyCode()))
                    .build());
        }
    }

    /** Sends rows to acme.risk.v1.ExposureValidationService. */
    static final class ExposureValidationDestination implements Destination {
        private final ExposureValidationServiceGrpc.ExposureValidationServiceBlockingStub stub;

        ExposureValidationDestination(ChannelRegistry channels) {
            this.stub = ExposureValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureValidationService"));
        }

        @Override
        public void apply(Fields row) {
            stub.normalizeExposure(NormalizeExposureRequest.newBuilder()
                    .setDetails(NormalizeExposureRequest.Details.newBuilder().setLocale(row.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PurchaseRequisitionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionCalculationService"));
        var got = reader.comparePurchaseRequisitionOptions(ComparePurchaseRequisitionOptionsRequest.newBuilder().setPurchaseRequisitionId("default-push-purchase-requisition-options-id").build());
        Fields row = new Fields(
                got.getResult().getCorrelationId(),
                got.getBreakdown().getCurrencyCode(),
                Text.normalize(got.getPurchaseRequisition().getNumber()),
                got.getPurchaseRequisition().getNotes());
        for (Destination destination : List.of(
                new FulfillmentQueryDestination(channels),
                new ExposureValidationDestination(channels))) {
            destination.apply(row);
        }
    }
}
