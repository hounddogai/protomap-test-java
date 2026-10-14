package com.acme.finance.ops.closeopsimporter;

import com.acme.banking.v1.ExplainStandingOrderDecisionRequest;
import com.acme.banking.v1.StandingOrder;
import com.acme.banking.v1.StandingOrderValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.keymanagement.v1.CryptoKeyServiceGrpc;
import com.acme.keymanagement.v1.SearchCryptoKeysRequest;

/** Reads acme.keymanagement.v1.CryptoKeyService/SearchCryptoKeys and hands what it keeps to acme.banking.v1.StandingOrderValidationService. */
final class SyncCryptoKeysToken {
    private SyncCryptoKeysToken() {}

    /** What the job keeps of each SearchCryptoKeys response. */
    record Snapshot(String nextPageToken, String correlationId, String status, String message) {}

    /** Hands items to acme.banking.v1.StandingOrderValidationService. */
    static final class StandingOrderValidationSink {
        private final StandingOrderValidationServiceGrpc.StandingOrderValidationServiceBlockingStub stub;

        StandingOrderValidationSink(ChannelRegistry channels) {
            this.stub = StandingOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderValidationService"));
        }

        void apply(Snapshot item) {
            stub.explainStandingOrderDecision(ExplainStandingOrderDecisionRequest.newBuilder()
                    .setStandingOrder(StandingOrder.newBuilder().setStandingOrderId(item.nextPageToken()).setTitle(item.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CryptoKeyServiceGrpc.newBlockingStub(channels.lookup("acme.keymanagement.v1.CryptoKeyService"));
        var response = reader.searchCryptoKeys(SearchCryptoKeysRequest.newBuilder().setOrderBy("live-sync-crypto-keys-token").build());
        Snapshot item = new Snapshot(
                response.getPageInfo().getNextPageToken(),
                response.getResult().getCorrelationId(),
                response.getResult().getStatus(),
                response.getResult().getMessage());
        new StandingOrderValidationSink(channels).apply(item);
    }
}
