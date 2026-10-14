package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionCheckpointStores {
    private CashPositionCheckpointStores() {}

    public static CashPositionCheckpointStore newMemoryCashPositionCheckpointStore() {
        return new MemoryCashPositionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionCheckpointStore newCachedCashPositionCheckpointStore(CashPositionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCashPositionCheckpointStore(
                inner,
                Caches.<CashPositionCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionCheckpoint> findCashPositionCheckpoints(CashPositionCheckpointStore store, CashPositionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
