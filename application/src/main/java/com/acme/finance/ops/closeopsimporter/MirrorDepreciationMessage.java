package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.DepreciationValidationServiceGrpc;
import com.acme.assets.v1.ScoreDepreciationRequest;
import com.acme.catalog.v1.DeleteProductRequest;
import com.acme.catalog.v1.ProductServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.assets.v1.DepreciationValidationService/ScoreDepreciation and hands what it keeps to acme.catalog.v1.ProductService. */
final class MirrorDepreciationMessage {
    private MirrorDepreciationMessage() {}

    /** What the job keeps of each ScoreDepreciation response. */
    record Extract(String message, String currencyCode) {}

    /** Writes rows to acme.catalog.v1.ProductService. */
    static final class ProductDestination {
        private final ProductServiceGrpc.ProductServiceBlockingStub stub;

        ProductDestination(ChannelRegistry channels) {
            this.stub = ProductServiceGrpc.newBlockingStub(channels.lookup("acme.catalog.v1.ProductService"));
        }

        void send(Extract row) {
            stub.deleteProduct(DeleteProductRequest.newBuilder()
                    .setReason(row.message())
                    .setEtag(row.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DepreciationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationValidationService"));
        var response = upstream.scoreDepreciation(ScoreDepreciationRequest.newBuilder().setReason("default-mirror-depreciation-message").build());
        Extract row = new Extract(
                response.getResult().getMessage(),
                Text.normalize(response.getBreakdown().getCurrencyCode()));
        new ProductDestination(channels).send(row);
    }
}
