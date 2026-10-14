package com.acme.finance.ops.revrecexporter;

import com.acme.assets.v1.DepreciationValidationServiceGrpc;
import com.acme.assets.v1.LintDepreciationsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.keymanagement.v1.CloneCryptoKeyRequest;
import com.acme.keymanagement.v1.CryptoKey;
import com.acme.keymanagement.v1.CryptoKeyServiceGrpc;
import com.acme.merchandising.v1.CollectionQueryServiceGrpc;
import com.acme.merchandising.v1.ResolveCollectionsRequest;
import java.util.Map;

/** Reads acme.merchandising.v1.CollectionQueryService/ResolveCollections and hands what it keeps to the handoff of its kind. */
final class CarryCollectionsToken {
    private CarryCollectionsToken() {}

    /** What the job keeps of each ResolveCollections response. */
    record Fields(String nextPageToken, String correlationId, String message, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void deliver(Fields item);
    }

    /** Passes items to acme.keymanagement.v1.CryptoKeyService. */
    static final class CryptoKeyHandoff implements Handoff {
        private final CryptoKeyServiceGrpc.CryptoKeyServiceBlockingStub stub;

        CryptoKeyHandoff(ChannelRegistry channels) {
            this.stub = CryptoKeyServiceGrpc.newBlockingStub(channels.lookup("acme.keymanagement.v1.CryptoKeyService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.cloneCryptoKey(CloneCryptoKeyRequest.newBuilder()
                    .setRequestId(item.correlationId())
                    .setCryptoKey(CryptoKey.newBuilder().setCryptoKeyId(item.nextPageToken()))
                    .build());
        }
    }

    /** Sends items to acme.assets.v1.DepreciationValidationService. */
    static final class DepreciationValidationHandoff implements Handoff {
        private final DepreciationValidationServiceGrpc.DepreciationValidationServiceBlockingStub stub;

        DepreciationValidationHandoff(ChannelRegistry channels) {
            this.stub = DepreciationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationValidationService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.lintDepreciations(LintDepreciationsRequest.newBuilder()
                    .setDepreciationId(item.correlationId())
                    .setReason(item.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CollectionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.merchandising.v1.CollectionQueryService"));
        var found = source.resolveCollections(ResolveCollectionsRequest.newBuilder().build());
        Fields item = new Fields(
                found.getPageInfo().getNextPageToken(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getMessage(),
                found.getResult().getStatus());
        Map<String, Handoff> registry = Map.of(
                "crypto-key", new CryptoKeyHandoff(channels),
                "depreciation-validation", new DepreciationValidationHandoff(channels));
        registry.get("crypto-key").deliver(item);
    }
}
