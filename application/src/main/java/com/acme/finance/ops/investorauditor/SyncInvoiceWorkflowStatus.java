package com.acme.finance.ops.investorauditor;

import com.acme.billing.v1.InvoiceWorkflowServiceGrpc;
import com.acme.billing.v1.RetryInvoiceWorkflowRequest;
import com.acme.content.v1.ArticleServiceGrpc;
import com.acme.content.v1.GetArticleRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.shipping.v1.LookupShipmentRequest;
import com.acme.shipping.v1.ShipmentQueryServiceGrpc;

/** Reads acme.billing.v1.InvoiceWorkflowService/RetryInvoiceWorkflow and hands what it keeps to the destination of its kind. */
final class SyncInvoiceWorkflowStatus {
    private SyncInvoiceWorkflowStatus() {}

    /** What the job keeps of each RetryInvoiceWorkflow response. */
    record Snapshot(String status, String outcomeStatus, String message, String correlationId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Destination {
        final void forward(Snapshot entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Snapshot entry);
    }

    /** Sends entries to acme.content.v1.ArticleService. */
    static final class ArticleDestination extends Destination {
        private final ArticleServiceGrpc.ArticleServiceBlockingStub stub;

        ArticleDestination(ChannelRegistry channels) {
            this.stub = ArticleServiceGrpc.newBlockingStub(channels.lookup("acme.content.v1.ArticleService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.getArticle(GetArticleRequest.newBuilder().setArticleId(entry.message()).build());
        }
    }

    /** Hands entries to acme.shipping.v1.ShipmentQueryService. */
    static final class ShipmentQueryDestination extends Destination {
        private final ShipmentQueryServiceGrpc.ShipmentQueryServiceBlockingStub stub;

        ShipmentQueryDestination(ChannelRegistry channels) {
            this.stub = ShipmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.shipping.v1.ShipmentQueryService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.lookupShipment(LookupShipmentRequest.newBuilder().setShipmentId(entry.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = InvoiceWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceWorkflowService"));
        var response = reader.retryInvoiceWorkflow(RetryInvoiceWorkflowRequest.newBuilder().setInvoiceId("current-sync-invoice-workflow-status").build());
        Snapshot entry = new Snapshot(
                response.getResult().getStatus(),
                response.getOutcome().getStatus(),
                Text.normalize(response.getResult().getMessage()),
                Text.normalize(response.getResult().getCorrelationId()));
        Destination destination = new ArticleDestination(channels);
        destination.forward(entry);
    }
}
