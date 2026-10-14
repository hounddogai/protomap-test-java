package com.acme.finance.ops.revrecexporter;

import com.acme.fanportal.v1.FanSessionServiceGrpc;
import com.acme.fanportal.v1.ListFanSessionsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lineage.v1.LineageNodeServiceGrpc;
import com.acme.lineage.v1.ListLineageNodesRequest;
import com.acme.procurement.v1.GoodsReceipt;
import com.acme.procurement.v1.GoodsReceiptValidationServiceGrpc;
import com.acme.procurement.v1.ScoreGoodsReceiptRequest;
import java.util.List;

/** Reads acme.fanportal.v1.FanSessionService/ListFanSessions and hands what it keeps to the target of its kind. */
final class CopyFanSessionsStatus {
    private CopyFanSessionsStatus() {}

    /** What the job keeps of each ListFanSessions response. */
    record Fields(String status, String nextPageToken) {}

    /** Where the job hands each entry. */
    interface Target {
        void forward(Fields entry);
    }

    /** Hands entries to acme.procurement.v1.GoodsReceiptValidationService. */
    static final class GoodsReceiptValidationTarget implements Target {
        private final GoodsReceiptValidationServiceGrpc.GoodsReceiptValidationServiceBlockingStub stub;

        GoodsReceiptValidationTarget(ChannelRegistry channels) {
            this.stub = GoodsReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptValidationService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.scoreGoodsReceipt(ScoreGoodsReceiptRequest.newBuilder()
                    .setGoodsReceipt(GoodsReceipt.newBuilder().setNotes(entry.nextPageToken()))
                    .setDetails(ScoreGoodsReceiptRequest.Details.newBuilder().setCurrencyCode(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.lineage.v1.LineageNodeService. */
    static final class LineageNodeTarget implements Target {
        private final LineageNodeServiceGrpc.LineageNodeServiceBlockingStub stub;

        LineageNodeTarget(ChannelRegistry channels) {
            this.stub = LineageNodeServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.listLineageNodes(ListLineageNodesRequest.newBuilder()
                    .setFilter(ListLineageNodesRequest.Filter.newBuilder().setOwnerId(entry.nextPageToken()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FanSessionServiceGrpc.newBlockingStub(channels.lookup("acme.fanportal.v1.FanSessionService"));
        var response = source.listFanSessions(ListFanSessionsRequest.newBuilder().setOrderBy("current-copy-fan-sessions-status").build());
        Fields entry = new Fields(response.getResult().getStatus(), response.getPageInfo().getNextPageToken());
        for (Target target : List.of(
                new GoodsReceiptValidationTarget(channels),
                new LineageNodeTarget(channels))) {
            target.forward(entry);
        }
    }
}
