package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCashPositionRequestStores {
    private PendingCashPositionRequestStores() {}

    public static PendingCashPositionRequestStore newMemoryPendingCashPositionRequestStore() {
        return new MemoryPendingCashPositionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCashPositionRequestStore newCachedPendingCashPositionRequestStore(PendingCashPositionRequestStore inner, int ttl, Clock clock) {
        return new CachedPendingCashPositionRequestStore(
                inner,
                Caches.<PendingCashPositionRequest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingCashPositionRequest> findPendingCashPositionRequests(PendingCashPositionRequestStore store, PendingCashPositionRequestQuery query) {
        return query.apply(store.list());
    }
}
