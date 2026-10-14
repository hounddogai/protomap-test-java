package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionRollupStores {
    private CashPositionRollupStores() {}

    public static CashPositionRollupStore newMemoryCashPositionRollupStore() {
        return new MemoryCashPositionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionRollupStore newCachedCashPositionRollupStore(CashPositionRollupStore inner, int ttl, Clock clock) {
        return new CachedCashPositionRollupStore(inner, Caches.<CashPositionRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CashPositionRollup> findCashPositionRollups(CashPositionRollupStore store, CashPositionRollupQuery query) {
        return query.apply(store.list());
    }
}
