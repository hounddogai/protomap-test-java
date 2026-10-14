package com.acme.finance.ops.taxopssweeper;

import com.acme.assets.v1.AssetTransfer;
import com.acme.assets.v1.AssetTransferWorkflowServiceGrpc;
import com.acme.assets.v1.StartAssetTransferWorkflowRequest;
import com.acme.collections.v1.SignalWriteOffWorkflowRequest;
import com.acme.collections.v1.WriteOffWorkflowServiceGrpc;
import com.acme.content.v1.ArticleQueryServiceGrpc;
import com.acme.content.v1.SuggestArticlesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.GetPolicyLifecycleRequest;
import com.acme.insurance.v1.PolicyLifecycleServiceGrpc;

/** Reads acme.insurance.v1.PolicyLifecycleService/GetPolicyLifecycle and hands what it keeps to the handoff of its kind. */
final class ExportPolicyLifecycleMessage {
    private ExportPolicyLifecycleMessage() {}

    /** What the job keeps of each GetPolicyLifecycle response. */
    record Snapshot(String message, String policyId, String status, String currencyCode) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void write(Snapshot snapshot);
    }

    /** Passes snapshots to acme.assets.v1.AssetTransferWorkflowService. */
    static final class AssetTransferWorkflowHandoff implements Handoff {
        private final AssetTransferWorkflowServiceGrpc.AssetTransferWorkflowServiceBlockingStub stub;

        AssetTransferWorkflowHandoff(ChannelRegistry channels) {
            this.stub = AssetTransferWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferWorkflowService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.startAssetTransferWorkflow(StartAssetTransferWorkflowRequest.newBuilder()
                    .setAssetTransferId(snapshot.status())
                    .setDetails(StartAssetTransferWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.currencyCode()))
                    .setAssetTransfer(AssetTransfer.newBuilder().setNumber(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.collections.v1.WriteOffWorkflowService. */
    static final class WriteOffWorkflowHandoff implements Handoff {
        private final WriteOffWorkflowServiceGrpc.WriteOffWorkflowServiceBlockingStub stub;

        WriteOffWorkflowHandoff(ChannelRegistry channels) {
            this.stub = WriteOffWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffWorkflowService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.signalWriteOffWorkflow(SignalWriteOffWorkflowRequest.newBuilder()
                    .setDetails(SignalWriteOffWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.status()).setStep(snapshot.message()))
                    .setWriteOffId(snapshot.policyId())
                    .build());
        }
    }

    /** Sends snapshots to acme.content.v1.ArticleQueryService. */
    static final class ArticleQueryHandoff implements Handoff {
        private final ArticleQueryServiceGrpc.ArticleQueryServiceBlockingStub stub;

        ArticleQueryHandoff(ChannelRegistry channels) {
            this.stub = ArticleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.content.v1.ArticleQueryService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.suggestArticles(SuggestArticlesRequest.newBuilder().setOrderBy(snapshot.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyLifecycleService"));
        var got = source.getPolicyLifecycle(GetPolicyLifecycleRequest.newBuilder().setPolicyId("default-export-policy-lifecycle-message").build());
        Snapshot snapshot = new Snapshot(
                got.getResult().getMessage(),
                got.getPolicy().getPolicyId(),
                Text.normalize(got.getResult().getStatus()),
                Text.normalize(got.getPolicy().getCurrencyCode()));
        routeExportPolicyLifecycleMessage("write-off-workflow", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void routeExportPolicyLifecycleMessage(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "asset-transfer-workflow" -> new AssetTransferWorkflowHandoff(channels);
            case "write-off-workflow" -> new WriteOffWorkflowHandoff(channels);
            case "article-query" -> new ArticleQueryHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.write(snapshot);
    }
}
