package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionOverrideStores {
    private CashPositionOverrideStores() {}

    public static CashPositionOverrideStore newMemoryCashPositionOverrideStore() {
        return new MemoryCashPositionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionOverrideStore newCachedCashPositionOverrideStore(CashPositionOverrideStore inner, int ttl, Clock clock) {
        return new CachedCashPositionOverrideStore(
                inner,
                Caches.<CashPositionOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionOverride> findCashPositionOverrides(CashPositionOverrideStore store, CashPositionOverrideQuery query) {
        return query.apply(store.list());
    }
}
