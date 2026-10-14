package com.acme.finance.ops.closeopssync;

import com.acme.assets.v1.AssetTransfer;
import com.acme.assets.v1.AssetTransferWorkflowServiceGrpc;
import com.acme.assets.v1.SignalAssetTransferWorkflowRequest;
import com.acme.audit.v1.AuditEventQueryServiceGrpc;
import com.acme.audit.v1.BrowseAuditEventsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.audit.v1.AuditEventQueryService/BrowseAuditEvents and hands what it keeps to acme.assets.v1.AssetTransferWorkflowService. */
final class PropagateAuditEventsToken {
    private PropagateAuditEventsToken() {}

    /** What the job keeps of each BrowseAuditEvents response. */
    record Entry(String nextPageToken, String correlationId, String status, String message) {}

    /** Hands items to acme.assets.v1.AssetTransferWorkflowService. */
    static final class AssetTransferWorkflowDestination {
        private final AssetTransferWorkflowServiceGrpc.AssetTransferWorkflowServiceBlockingStub stub;

        AssetTransferWorkflowDestination(ChannelRegistry channels) {
            this.stub = AssetTransferWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferWorkflowService"));
        }

        void write(Entry item) {
            stub.signalAssetTransferWorkflow(SignalAssetTransferWorkflowRequest.newBuilder()
                    .setAssetTransfer(AssetTransfer.newBuilder().setNotes(item.message()))
                    .setAssetTransferId(item.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AuditEventQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventQueryService"));
        var found = reader.browseAuditEvents(BrowseAuditEventsRequest.newBuilder().setOrderBy("nightly-propagate-audit-events-token").build());
        Entry item = new Entry(
                found.getPageInfo().getNextPageToken(),
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getStatus()),
                found.getResult().getMessage());
        new AssetTransferWorkflowDestination(channels).write(item);
    }
}
