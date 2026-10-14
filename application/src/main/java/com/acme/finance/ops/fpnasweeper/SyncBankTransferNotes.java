package com.acme.finance.ops.fpnasweeper;

import com.acme.catalog.v1.CountProductsRequest;
import com.acme.catalog.v1.ProductQueryServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.media.v1.MediaAsset;
import com.acme.media.v1.MediaAssetServiceGrpc;
import com.acme.media.v1.UpdateMediaAssetRequest;
import com.acme.suppliers.v1.RetrySupplierWorkflowRequest;
import com.acme.suppliers.v1.SupplierWorkflowServiceGrpc;
import com.acme.treasury.v1.BankTransferValidationServiceGrpc;
import com.acme.treasury.v1.ScoreBankTransferRequest;

/** Reads acme.treasury.v1.BankTransferValidationService/ScoreBankTransfer and hands what it keeps to the handoff of its kind. */
final class SyncBankTransferNotes {
    private SyncBankTransferNotes() {}

    /** What the job keeps of each ScoreBankTransfer response. */
    record Entry(String notes, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void deliver(Entry snapshot);
    }

    /** Sends snapshots to acme.catalog.v1.ProductQueryService. */
    static final class ProductQueryHandoff implements Handoff {
        private final ProductQueryServiceGrpc.ProductQueryServiceBlockingStub stub;

        ProductQueryHandoff(ChannelRegistry channels) {
            this.stub = ProductQueryServiceGrpc.newBlockingStub(channels.lookup("acme.catalog.v1.ProductQueryService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.countProducts(CountProductsRequest.newBuilder()
                    .setOrderBy(snapshot.correlationId())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.notes()))
                    .build());
        }
    }

    /** Hands snapshots to acme.suppliers.v1.SupplierWorkflowService. */
    static final class SupplierWorkflowHandoff implements Handoff {
        private final SupplierWorkflowServiceGrpc.SupplierWorkflowServiceBlockingStub stub;

        SupplierWorkflowHandoff(ChannelRegistry channels) {
            this.stub = SupplierWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierWorkflowService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.retrySupplierWorkflow(RetrySupplierWorkflowRequest.newBuilder()
                    .setSupplier(com.acme.suppliers.v1.Supplier.newBuilder().setSupplierId(snapshot.correlationId()))
                    .setDetails(RetrySupplierWorkflowRequest.Details.newBuilder().setStep(snapshot.notes()))
                    .build());
        }
    }

    /** Writes snapshots to acme.media.v1.MediaAssetService. */
    static final class MediaAssetHandoff implements Handoff {
        private final MediaAssetServiceGrpc.MediaAssetServiceBlockingStub stub;

        MediaAssetHandoff(ChannelRegistry channels) {
            this.stub = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.updateMediaAsset(UpdateMediaAssetRequest.newBuilder()
                    .setMediaAsset(MediaAsset.newBuilder().setCode(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BankTransferValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferValidationService"));
        var response = origin.scoreBankTransfer(ScoreBankTransferRequest.newBuilder().setReason("main-sync-bank-transfer-notes").build());
        Entry snapshot = new Entry(response.getBankTransfer().getNotes(), response.getResult().getCorrelationId());
        Handoff[] chain = {
            new ProductQueryHandoff(channels),
            new SupplierWorkflowHandoff(channels),
            new MediaAssetHandoff(channels)
        };
        chain[1].deliver(snapshot);
    }
}
