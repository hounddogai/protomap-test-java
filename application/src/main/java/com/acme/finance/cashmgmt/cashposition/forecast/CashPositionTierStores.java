package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionTierStores {
    private CashPositionTierStores() {}

    public static CashPositionTierStore newMemoryCashPositionTierStore() {
        return new MemoryCashPositionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionTierStore newCachedCashPositionTierStore(CashPositionTierStore inner, int ttl, Clock clock) {
        return new CachedCashPositionTierStore(inner, Caches.<CashPositionTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CashPositionTier> findCashPositionTiers(CashPositionTierStore store, CashPositionTierQuery query) {
        return query.apply(store.list());
    }
}
