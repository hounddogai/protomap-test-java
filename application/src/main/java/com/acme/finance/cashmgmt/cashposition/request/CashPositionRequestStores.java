package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionRequestStores {
    private CashPositionRequestStores() {}

    public static CashPositionRequestStore newMemoryCashPositionRequestStore() {
        return new MemoryCashPositionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionRequestStore newCachedCashPositionRequestStore(CashPositionRequestStore inner, int ttl, Clock clock) {
        return new CachedCashPositionRequestStore(
                inner,
                Caches.<CashPositionRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionRequest> findCashPositionRequests(CashPositionRequestStore store, CashPositionRequestQuery query) {
        return query.apply(store.list());
    }
}
