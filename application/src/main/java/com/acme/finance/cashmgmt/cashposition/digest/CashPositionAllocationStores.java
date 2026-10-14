package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionAllocationStores {
    private CashPositionAllocationStores() {}

    public static CashPositionAllocationStore newMemoryCashPositionAllocationStore() {
        return new MemoryCashPositionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionAllocationStore newCachedCashPositionAllocationStore(CashPositionAllocationStore inner, int ttl, Clock clock) {
        return new CachedCashPositionAllocationStore(
                inner,
                Caches.<CashPositionAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionAllocation> findCashPositionAllocations(CashPositionAllocationStore store, CashPositionAllocationQuery query) {
        return query.apply(store.list());
    }
}
