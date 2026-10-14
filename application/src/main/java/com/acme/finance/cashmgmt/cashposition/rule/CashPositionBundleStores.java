package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionBundleStores {
    private CashPositionBundleStores() {}

    public static CashPositionBundleStore newMemoryCashPositionBundleStore() {
        return new MemoryCashPositionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionBundleStore newCachedCashPositionBundleStore(CashPositionBundleStore inner, int ttl, Clock clock) {
        return new CachedCashPositionBundleStore(inner, Caches.<CashPositionBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CashPositionBundle> findCashPositionBundles(CashPositionBundleStore store, CashPositionBundleQuery query) {
        return query.apply(store.list());
    }
}
