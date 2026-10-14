package com.acme.finance.ops.investorauditor;

import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastWorkflowServiceGrpc;
import com.acme.budgeting.v1.ResumeForecastWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fulfillment.v1.CloneFulfillmentRequest;
import com.acme.fulfillment.v1.FulfillmentServiceGrpc;
import com.acme.invoicing.v1.DeleteInvoiceBatchRequest;
import com.acme.invoicing.v1.InvoiceBatchServiceGrpc;

/** Reads acme.fulfillment.v1.FulfillmentService/CloneFulfillment and hands what it keeps to the sink of its kind. */
final class ExportFulfillmentId {
    private ExportFulfillmentId() {}

    /** What the job keeps of each CloneFulfillment response. */
    record Fields(String correlationId, String fulfillmentId, String number, String notes) {}

    /** Hands each item on, after noting it. */
    abstract static class Sink {
        final void write(Fields item) {
            System.out.println("handing off " + item.correlationId());
            perform(item);
        }

        protected abstract void perform(Fields item);
    }

    /** Hands items to acme.budgeting.v1.ForecastWorkflowService. */
    static final class ForecastWorkflowSink extends Sink {
        private final ForecastWorkflowServiceGrpc.ForecastWorkflowServiceBlockingStub stub;

        ForecastWorkflowSink(ChannelRegistry channels) {
            this.stub = ForecastWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastWorkflowService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.resumeForecastWorkflow(ResumeForecastWorkflowRequest.newBuilder()
                    .setReason(item.notes())
                    .setDetails(ResumeForecastWorkflowRequest.Details.newBuilder().setInitiatedBy(item.number()))
                    .setForecast(Forecast.newBuilder().setNotes(item.fulfillmentId()))
                    .build());
        }
    }

    /** Hands items to acme.invoicing.v1.InvoiceBatchService. */
    static final class InvoiceBatchSink extends Sink {
        private final InvoiceBatchServiceGrpc.InvoiceBatchServiceBlockingStub stub;

        InvoiceBatchSink(ChannelRegistry channels) {
            this.stub = InvoiceBatchServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.deleteInvoiceBatch(DeleteInvoiceBatchRequest.newBuilder().setEtag(item.correlationId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FulfillmentServiceGrpc.newBlockingStub(channels.lookup("acme.fulfillment.v1.FulfillmentService"));
        var response = source.cloneFulfillment(CloneFulfillmentRequest.newBuilder().setRequestId("main-export-fulfillment-id").build());
        Fields item = new Fields(
                response.getResult().getCorrelationId(),
                response.getFulfillment().getFulfillmentId(),
                response.getFulfillment().getNumber(),
                response.getFulfillment().getNotes());
        Sink sink = new InvoiceBatchSink(channels);
        sink.write(item);
    }
}
