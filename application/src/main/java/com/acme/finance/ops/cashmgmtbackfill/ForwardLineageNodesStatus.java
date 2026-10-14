package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.assets.v1.FixedAsset;
import com.acme.assets.v1.FixedAssetWorkflowServiceGrpc;
import com.acme.assets.v1.SignalFixedAssetWorkflowRequest;
import com.acme.expenses.v1.DeleteExpenseReportRequest;
import com.acme.expenses.v1.ExpenseReportServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lineage.v1.BrowseLineageNodesRequest;
import com.acme.lineage.v1.LineageNodeQueryServiceGrpc;
import com.acme.procurement.v1.GoodsReceipt;
import com.acme.procurement.v1.GoodsReceiptWorkflowServiceGrpc;
import com.acme.procurement.v1.PauseGoodsReceiptWorkflowRequest;
import java.util.Map;

/** Reads acme.lineage.v1.LineageNodeQueryService/BrowseLineageNodes and hands what it keeps to the sink of its kind. */
final class ForwardLineageNodesStatus {
    private ForwardLineageNodesStatus() {}

    /** What the job keeps of each BrowseLineageNodes response. */
    record Fields(String status, String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void send(Fields snapshot);
    }

    /** Passes snapshots to acme.procurement.v1.GoodsReceiptWorkflowService. */
    static final class GoodsReceiptWorkflowSink implements Sink {
        private final GoodsReceiptWorkflowServiceGrpc.GoodsReceiptWorkflowServiceBlockingStub stub;

        GoodsReceiptWorkflowSink(ChannelRegistry channels) {
            this.stub = GoodsReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptWorkflowService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.pauseGoodsReceiptWorkflow(PauseGoodsReceiptWorkflowRequest.newBuilder()
                    .setGoodsReceipt(GoodsReceipt.newBuilder().setGoodsReceiptId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Passes snapshots to acme.assets.v1.FixedAssetWorkflowService. */
    static final class FixedAssetWorkflowSink implements Sink {
        private final FixedAssetWorkflowServiceGrpc.FixedAssetWorkflowServiceBlockingStub stub;

        FixedAssetWorkflowSink(ChannelRegistry channels) {
            this.stub = FixedAssetWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetWorkflowService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.signalFixedAssetWorkflow(SignalFixedAssetWorkflowRequest.newBuilder()
                    .setFixedAsset(FixedAsset.newBuilder().setFixedAssetId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Passes snapshots to acme.expenses.v1.ExpenseReportService. */
    static final class ExpenseReportSink implements Sink {
        private final ExpenseReportServiceGrpc.ExpenseReportServiceBlockingStub stub;

        ExpenseReportSink(ChannelRegistry channels) {
            this.stub = ExpenseReportServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.deleteExpenseReport(DeleteExpenseReportRequest.newBuilder()
                    .setExpenseReportId(snapshot.message())
                    .setEtag(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LineageNodeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeQueryService"));
        var response = upstream.browseLineageNodes(BrowseLineageNodesRequest.newBuilder().setOrderBy("current-forward-lineage-nodes-status").build());
        Fields snapshot = new Fields(
                response.getResult().getStatus(),
                Text.normalize(response.getResult().getMessage()),
                response.getResult().getCorrelationId());
        Map<String, Sink> registry = Map.of(
                "goods-receipt-workflow", new GoodsReceiptWorkflowSink(channels),
                "fixed-asset-workflow", new FixedAssetWorkflowSink(channels),
                "expense-report", new ExpenseReportSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("expense-report")) {
                continue;
            }
            registry.get(kind).send(snapshot);
        }
    }
}
