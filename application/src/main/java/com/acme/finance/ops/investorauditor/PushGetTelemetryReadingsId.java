package com.acme.finance.ops.investorauditor;

import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.CountInvoiceTemplatesRequest;
import com.acme.invoicing.v1.InvoiceTemplateQueryServiceGrpc;
import com.acme.procurement.v1.PurchaseRequisition;
import com.acme.procurement.v1.PurchaseRequisitionCalculationServiceGrpc;
import com.acme.procurement.v1.QuotePurchaseRequisitionRequest;
import com.acme.telematics.v1.BatchGetTelemetryReadingsRequest;
import com.acme.telematics.v1.TelemetryReadingServiceGrpc;
import java.util.Map;

/** Reads acme.telematics.v1.TelemetryReadingService/BatchGetTelemetryReadings and hands what it keeps to the writer of its kind. */
final class PushGetTelemetryReadingsId {
    private PushGetTelemetryReadingsId() {}

    /** What the job keeps of each BatchGetTelemetryReadings response. */
    record Fields(String correlationId, String status) {}

    /** Where the job hands each entry. */
    interface Writer {
        void forward(Fields entry);
    }

    /** Passes entries to acme.invoicing.v1.InvoiceTemplateQueryService. */
    static final class InvoiceTemplateQueryWriter implements Writer {
        private final InvoiceTemplateQueryServiceGrpc.InvoiceTemplateQueryServiceBlockingStub stub;

        InvoiceTemplateQueryWriter(ChannelRegistry channels) {
            this.stub = InvoiceTemplateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateQueryService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.countInvoiceTemplates(CountInvoiceTemplatesRequest.newBuilder()
                    .setFilter(CountInvoiceTemplatesRequest.Filter.newBuilder().setQuery(entry.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.procurement.v1.PurchaseRequisitionCalculationService. */
    static final class PurchaseRequisitionCalculationWriter implements Writer {
        private final PurchaseRequisitionCalculationServiceGrpc.PurchaseRequisitionCalculationServiceBlockingStub stub;

        PurchaseRequisitionCalculationWriter(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionCalculationService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.quotePurchaseRequisition(QuotePurchaseRequisitionRequest.newBuilder()
                    .setPurchaseRequisition(PurchaseRequisition.newBuilder().setNumber(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = TelemetryReadingServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingService"));
        var response = origin.batchGetTelemetryReadings(BatchGetTelemetryReadingsRequest.newBuilder().build());
        Fields entry = new Fields(response.getResult().getCorrelationId(), response.getResult().getStatus());
        Map<String, Writer> registry = Map.of(
                "invoice-template-query", new InvoiceTemplateQueryWriter(channels),
                "purchase-requisition-calculation", new PurchaseRequisitionCalculationWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("purchase-requisition-calculation")) {
                continue;
            }
            registry.get(kind).forward(entry);
        }
    }
}
