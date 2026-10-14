package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionAdjustmentStores {
    private CashPositionAdjustmentStores() {}

    public static CashPositionAdjustmentStore newMemoryCashPositionAdjustmentStore() {
        return new MemoryCashPositionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionAdjustmentStore newCachedCashPositionAdjustmentStore(CashPositionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedCashPositionAdjustmentStore(
                inner,
                Caches.<CashPositionAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionAdjustment> findCashPositionAdjustments(CashPositionAdjustmentStore store, CashPositionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
