package com.acme.finance.ops.fpnasweeper;

import com.acme.assets.v1.FixedAssetValidationServiceGrpc;
import com.acme.assets.v1.GetFixedAssetRulesRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.DeletePolicyRequest;
import com.acme.insurance.v1.PolicyServiceGrpc;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderWorkflowServiceGrpc;
import com.acme.procurement.v1.StartPurchaseOrderWorkflowRequest;
import com.acme.treasury.v1.LiquidityForecastImportServiceGrpc;
import com.acme.treasury.v1.ListLiquidityForecastImportsRequest;
import com.acme.yards.v1.BrowseYardsRequest;
import com.acme.yards.v1.YardQueryServiceGrpc;

/** Reads acme.insurance.v1.PolicyService/DeletePolicy and hands what it keeps to the destination of its kind. */
final class RelayPolicyMessage {
    private RelayPolicyMessage() {}

    /** What the job keeps of each DeletePolicy response. */
    record Entry(String message, String status) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Destination {
        final void forward(Entry snapshot) {
            System.out.println("handing off " + snapshot.message());
            perform(snapshot);
        }

        protected abstract void perform(Entry snapshot);
    }

    /** Sends snapshots to acme.yards.v1.YardQueryService. */
    static final class YardQueryDestination extends Destination {
        private final YardQueryServiceGrpc.YardQueryServiceBlockingStub stub;

        YardQueryDestination(ChannelRegistry channels) {
            this.stub = YardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.yards.v1.YardQueryService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.browseYards(BrowseYardsRequest.newBuilder().setOrderBy(snapshot.message()).build());
        }
    }

    /** Passes snapshots to acme.assets.v1.FixedAssetValidationService. */
    static final class FixedAssetValidationDestination extends Destination {
        private final FixedAssetValidationServiceGrpc.FixedAssetValidationServiceBlockingStub stub;

        FixedAssetValidationDestination(ChannelRegistry channels) {
            this.stub = FixedAssetValidationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetValidationService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.getFixedAssetRules(GetFixedAssetRulesRequest.newBuilder()
                    .setFixedAssetId(snapshot.status())
                    .build());
        }
    }

    /** Hands snapshots to acme.procurement.v1.PurchaseOrderWorkflowService. */
    static final class PurchaseOrderWorkflowDestination extends Destination {
        private final PurchaseOrderWorkflowServiceGrpc.PurchaseOrderWorkflowServiceBlockingStub stub;

        PurchaseOrderWorkflowDestination(ChannelRegistry channels) {
            this.stub = PurchaseOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderWorkflowService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.startPurchaseOrderWorkflow(StartPurchaseOrderWorkflowRequest.newBuilder()
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNumber(snapshot.message()))
                    .setPurchaseOrderId(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.treasury.v1.LiquidityForecastImportService. */
    static final class LiquidityForecastImportDestination extends Destination {
        private final LiquidityForecastImportServiceGrpc.LiquidityForecastImportServiceBlockingStub stub;

        LiquidityForecastImportDestination(ChannelRegistry channels) {
            this.stub = LiquidityForecastImportServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastImportService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.listLiquidityForecastImports(ListLiquidityForecastImportsRequest.newBuilder()
                    .setOrderBy(snapshot.status())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PolicyServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyService"));
        var got = origin.deletePolicy(DeletePolicyRequest.newBuilder().setPolicyId("current-relay-policy-message").build());
        Entry snapshot = new Entry(Text.normalize(got.getResult().getMessage()), got.getResult().getStatus());
        Destination destination = new FixedAssetValidationDestination(channels);
        destination.forward(snapshot);
    }
}
