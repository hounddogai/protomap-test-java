package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionBaselineStores {
    private CashPositionBaselineStores() {}

    public static CashPositionBaselineStore newMemoryCashPositionBaselineStore() {
        return new MemoryCashPositionBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionBaselineStore newCachedCashPositionBaselineStore(CashPositionBaselineStore inner, int ttl, Clock clock) {
        return new CachedCashPositionBaselineStore(
                inner,
                Caches.<CashPositionBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionBaseline> findCashPositionBaselines(CashPositionBaselineStore store, CashPositionBaselineQuery query) {
        return query.apply(store.list());
    }
}
