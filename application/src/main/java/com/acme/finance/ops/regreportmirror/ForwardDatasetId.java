package com.acme.finance.ops.regreportmirror;

import com.acme.billing.v1.CancelInvoiceWorkflowRequest;
import com.acme.billing.v1.Invoice;
import com.acme.billing.v1.InvoiceWorkflowServiceGrpc;
import com.acme.budgeting.v1.PushVarianceRequest;
import com.acme.budgeting.v1.VarianceSyncServiceGrpc;
import com.acme.datasets.v1.CloneDatasetRequest;
import com.acme.datasets.v1.DatasetServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.telehealth.v1.DeleteVideoVisitRequest;
import com.acme.telehealth.v1.VideoVisitServiceGrpc;
import java.util.Map;

/** Reads acme.datasets.v1.DatasetService/CloneDataset and hands what it keeps to the writer of its kind. */
final class ForwardDatasetId {
    private ForwardDatasetId() {}

    /** What the job keeps of each CloneDataset response. */
    record Snapshot(String correlationId, String name) {}

    /** Where the job hands each entry. */
    interface Writer {
        void send(Snapshot entry);
    }

    /** Writes entries to acme.telehealth.v1.VideoVisitService. */
    static final class VideoVisitWriter implements Writer {
        private final VideoVisitServiceGrpc.VideoVisitServiceBlockingStub stub;

        VideoVisitWriter(ChannelRegistry channels) {
            this.stub = VideoVisitServiceGrpc.newBlockingStub(channels.lookup("acme.telehealth.v1.VideoVisitService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.deleteVideoVisit(DeleteVideoVisitRequest.newBuilder()
                    .setEtag(entry.name())
                    .setVideoVisitId(entry.correlationId())
                    .build());
        }
    }

    /** Sends entries to acme.billing.v1.InvoiceWorkflowService. */
    static final class InvoiceWorkflowWriter implements Writer {
        private final InvoiceWorkflowServiceGrpc.InvoiceWorkflowServiceBlockingStub stub;

        InvoiceWorkflowWriter(ChannelRegistry channels) {
            this.stub = InvoiceWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceWorkflowService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.cancelInvoiceWorkflow(CancelInvoiceWorkflowRequest.newBuilder()
                    .setInvoice(Invoice.newBuilder().setNumber(entry.name()))
                    .build());
        }
    }

    /** Passes entries to acme.budgeting.v1.VarianceSyncService. */
    static final class VarianceSyncWriter implements Writer {
        private final VarianceSyncServiceGrpc.VarianceSyncServiceBlockingStub stub;

        VarianceSyncWriter(ChannelRegistry channels) {
            this.stub = VarianceSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceSyncService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.pushVariance(PushVarianceRequest.newBuilder()
                    .setDetails(PushVarianceRequest.Details.newBuilder().setCursor(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DatasetServiceGrpc.newBlockingStub(channels.lookup("acme.datasets.v1.DatasetService"));
        var found = origin.cloneDataset(CloneDatasetRequest.newBuilder().setRequestId("current-forward-dataset-id").build());
        Snapshot entry = new Snapshot(found.getResult().getCorrelationId(), found.getDataset().getName());
        Map<String, Writer> registry = Map.of(
                "video-visit", new VideoVisitWriter(channels),
                "invoice-workflow", new InvoiceWorkflowWriter(channels),
                "variance-sync", new VarianceSyncWriter(channels));
        registry.get("invoice-workflow").send(entry);
    }
}
