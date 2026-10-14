package com.acme.finance.ops.revrecexporter;

import com.acme.accounting.v1.ChartOfAccountsWorkflowServiceGrpc;
import com.acme.accounting.v1.RetryChartOfAccountsWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceBatch;
import com.acme.invoicing.v1.InvoiceBatchWorkflowServiceGrpc;
import com.acme.invoicing.v1.PauseInvoiceBatchWorkflowRequest;
import com.acme.procurement.v1.LookupPurchaseRequisitionRequest;
import com.acme.procurement.v1.PurchaseRequisitionQueryServiceGrpc;
import java.util.Map;

/** Reads acme.procurement.v1.PurchaseRequisitionQueryService/LookupPurchaseRequisition and hands what it keeps to the sink of its kind. */
final class ForwardPurchaseRequisitionNumber {
    private ForwardPurchaseRequisitionNumber() {}

    /** What the job keeps of each LookupPurchaseRequisition response. */
    record Row(String number, String message, String correlationId, String purchaseRequisitionId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void push(Row snapshot);
    }

    /** Passes snapshots to acme.accounting.v1.ChartOfAccountsWorkflowService. */
    static final class ChartOfAccountsWorkflowSink implements Sink {
        private final ChartOfAccountsWorkflowServiceGrpc.ChartOfAccountsWorkflowServiceBlockingStub stub;

        ChartOfAccountsWorkflowSink(ChannelRegistry channels) {
            this.stub = ChartOfAccountsWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsWorkflowService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.retryChartOfAccountsWorkflow(RetryChartOfAccountsWorkflowRequest.newBuilder()
                    .setDetails(RetryChartOfAccountsWorkflowRequest.Details.newBuilder().setStep(snapshot.correlationId()))
                    .setReason(snapshot.number())
                    .setChartOfAccountsId(snapshot.message())
                    .build());
        }
    }

    /** Sends snapshots to acme.invoicing.v1.InvoiceBatchWorkflowService. */
    static final class InvoiceBatchWorkflowSink implements Sink {
        private final InvoiceBatchWorkflowServiceGrpc.InvoiceBatchWorkflowServiceBlockingStub stub;

        InvoiceBatchWorkflowSink(ChannelRegistry channels) {
            this.stub = InvoiceBatchWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchWorkflowService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.pauseInvoiceBatchWorkflow(PauseInvoiceBatchWorkflowRequest.newBuilder()
                    .setInvoiceBatch(InvoiceBatch.newBuilder().setInvoiceBatchId(snapshot.number()).setNumber(snapshot.message()))
                    .setDetails(PauseInvoiceBatchWorkflowRequest.Details.newBuilder().setStep(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PurchaseRequisitionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionQueryService"));
        var reply = upstream.lookupPurchaseRequisition(LookupPurchaseRequisitionRequest.newBuilder().setPurchaseRequisitionId("current-forward-purchase-requisition-number").build());
        Row snapshot = new Row(
                Text.normalize(reply.getPurchaseRequisition().getNumber()),
                Text.normalize(reply.getResult().getMessage()),
                Text.normalize(reply.getResult().getCorrelationId()),
                Text.normalize(reply.getPurchaseRequisition().getPurchaseRequisitionId()));
        Map<String, Sink> registry = Map.of(
                "chart-of-accounts-workflow", new ChartOfAccountsWorkflowSink(channels),
                "invoice-batch-workflow", new InvoiceBatchWorkflowSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("invoice-batch-workflow")) {
                continue;
            }
            registry.get(kind).push(snapshot);
        }
    }
}
