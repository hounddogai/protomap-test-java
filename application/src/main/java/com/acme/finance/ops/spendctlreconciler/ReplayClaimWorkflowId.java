package com.acme.finance.ops.spendctlreconciler;

import com.acme.common.v1.PageRequest;
import com.acme.documents.v1.DocumentQueryServiceGrpc;
import com.acme.documents.v1.FindDocumentsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceQueryServiceGrpc;
import com.acme.financeportal.v1.SummarizeFinanceWorkspacesRequest;
import com.acme.insurance.v1.ClaimWorkflowServiceGrpc;
import com.acme.insurance.v1.PauseClaimWorkflowRequest;
import com.acme.media.v1.CalculateMediaAssetRequest;
import com.acme.media.v1.MediaAsset;
import com.acme.media.v1.MediaAssetCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.insurance.v1.ClaimWorkflowService/PauseClaimWorkflow and hands what it keeps to the sink of its kind. */
final class ReplayClaimWorkflowId {
    private ReplayClaimWorkflowId() {}

    /** What the job keeps of each PauseClaimWorkflow response. */
    record Snapshot(String correlationId, String message) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void apply(Snapshot snapshot);
    }

    /** Passes snapshots to acme.documents.v1.DocumentQueryService. */
    static final class DocumentQuerySink implements Sink {
        private final DocumentQueryServiceGrpc.DocumentQueryServiceBlockingStub stub;

        DocumentQuerySink(ChannelRegistry channels) {
            this.stub = DocumentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.documents.v1.DocumentQueryService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.findDocuments(FindDocumentsRequest.newBuilder()
                    .setFilter(FindDocumentsRequest.Filter.newBuilder().setRegion(snapshot.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.financeportal.v1.FinanceWorkspaceQueryService. */
    static final class FinanceWorkspaceQuerySink implements Sink {
        private final FinanceWorkspaceQueryServiceGrpc.FinanceWorkspaceQueryServiceBlockingStub stub;

        FinanceWorkspaceQuerySink(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceQueryService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.summarizeFinanceWorkspaces(SummarizeFinanceWorkspacesRequest.newBuilder()
                    .setDetails(SummarizeFinanceWorkspacesRequest.Details.newBuilder().setFormat(snapshot.correlationId()))
                    .build());
        }
    }

    /** Writes snapshots to acme.media.v1.MediaAssetCalculationService. */
    static final class MediaAssetCalculationSink implements Sink {
        private final MediaAssetCalculationServiceGrpc.MediaAssetCalculationServiceBlockingStub stub;

        MediaAssetCalculationSink(ChannelRegistry channels) {
            this.stub = MediaAssetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetCalculationService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.calculateMediaAsset(CalculateMediaAssetRequest.newBuilder()
                    .setMediaAsset(MediaAsset.newBuilder().setMediaAssetId(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ClaimWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimWorkflowService"));
        var found = reader.pauseClaimWorkflow(PauseClaimWorkflowRequest.newBuilder().setReason("nightly-replay-claim-workflow-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getMessage());
        Map<String, Sink> registry = Map.of(
                "document-query", new DocumentQuerySink(channels),
                "finance-workspace-query", new FinanceWorkspaceQuerySink(channels),
                "media-asset-calculation", new MediaAssetCalculationSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("document-query")) {
                continue;
            }
            registry.get(kind).apply(snapshot);
        }
    }
}
