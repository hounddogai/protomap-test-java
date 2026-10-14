package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.CountDepreciationsRequest;
import com.acme.assets.v1.DepreciationQueryServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.GetHouseholdRulesRequest;
import com.acme.customers.v1.HouseholdValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.keymanagement.v1.CryptoKeyServiceGrpc;
import com.acme.keymanagement.v1.SearchCryptoKeysRequest;
import com.acme.treasury.v1.ActivateCashPositionRequest;
import com.acme.treasury.v1.CashPositionLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.assets.v1.DepreciationQueryService/CountDepreciations and hands what it keeps to the handoff of its kind. */
final class ExportDepreciationsMessage {
    private ExportDepreciationsMessage() {}

    /** What the job keeps of each CountDepreciations response. */
    record Entry(String message, String status, String correlationId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void send(Entry entry);
    }

    /** Sends entries to acme.treasury.v1.CashPositionLifecycleService. */
    static final class CashPositionLifecycleHandoff implements Handoff {
        private final CashPositionLifecycleServiceGrpc.CashPositionLifecycleServiceBlockingStub stub;

        CashPositionLifecycleHandoff(ChannelRegistry channels) {
            this.stub = CashPositionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionLifecycleService"));
        }

        @Override
        public void send(Entry entry) {
            stub.activateCashPosition(ActivateCashPositionRequest.newBuilder()
                    .setReason(entry.message())
                    .setCashPositionId(entry.status())
                    .build());
        }
    }

    /** Sends entries to acme.keymanagement.v1.CryptoKeyService. */
    static final class CryptoKeyHandoff implements Handoff {
        private final CryptoKeyServiceGrpc.CryptoKeyServiceBlockingStub stub;

        CryptoKeyHandoff(ChannelRegistry channels) {
            this.stub = CryptoKeyServiceGrpc.newBlockingStub(channels.lookup("acme.keymanagement.v1.CryptoKeyService"));
        }

        @Override
        public void send(Entry entry) {
            stub.searchCryptoKeys(SearchCryptoKeysRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.customers.v1.HouseholdValidationService. */
    static final class HouseholdValidationHandoff implements Handoff {
        private final HouseholdValidationServiceGrpc.HouseholdValidationServiceBlockingStub stub;

        HouseholdValidationHandoff(ChannelRegistry channels) {
            this.stub = HouseholdValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdValidationService"));
        }

        @Override
        public void send(Entry entry) {
            stub.getHouseholdRules(GetHouseholdRulesRequest.newBuilder()
                    .setHouseholdId(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DepreciationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationQueryService"));
        var response = origin.countDepreciations(CountDepreciationsRequest.newBuilder().setOrderBy("primary-export-depreciations-message").build());
        Entry entry = new Entry(
                response.getResult().getMessage(),
                response.getResult().getStatus(),
                response.getResult().getCorrelationId());
        routeExportDepreciationsMessage("crypto-key", entry, Map.of(
                "cash-position-lifecycle", new CashPositionLifecycleHandoff(channels),
                "crypto-key", new CryptoKeyHandoff(channels),
                "household-validation", new HouseholdValidationHandoff(channels)));
    }

    /** Hands an entry to the handoff registered for its kind. */
    static void routeExportDepreciationsMessage(String kind, Entry entry, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.send(entry);
    }
}
