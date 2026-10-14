package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseEntryStores {
    private RightOfUseEntryStores() {}

    public static RightOfUseEntryStore newMemoryRightOfUseEntryStore() {
        return new MemoryRightOfUseEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseEntryStore newCachedRightOfUseEntryStore(RightOfUseEntryStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseEntryStore(inner, Caches.<RightOfUseEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseEntry> findRightOfUseEntries(RightOfUseEntryStore store, RightOfUseEntryQuery query) {
        return query.apply(store.list());
    }
}
