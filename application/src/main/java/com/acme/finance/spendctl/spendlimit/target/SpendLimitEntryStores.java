package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitEntryStores {
    private SpendLimitEntryStores() {}

    public static SpendLimitEntryStore newMemorySpendLimitEntryStore() {
        return new MemorySpendLimitEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitEntryStore newCachedSpendLimitEntryStore(SpendLimitEntryStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitEntryStore(inner, Caches.<SpendLimitEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SpendLimitEntry> findSpendLimitEntries(SpendLimitEntryStore store, SpendLimitEntryQuery query) {
        return query.apply(store.list());
    }
}
