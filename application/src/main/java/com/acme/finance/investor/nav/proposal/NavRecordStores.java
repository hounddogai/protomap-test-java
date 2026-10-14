package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavRecordStores {
    private NavRecordStores() {}

    public static NavRecordStore newMemoryNavRecordStore() {
        return new MemoryNavRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavRecordStore newCachedNavRecordStore(NavRecordStore inner, int ttl, Clock clock) {
        return new CachedNavRecordStore(inner, Caches.<NavRecord>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NavRecord> findNavRecords(NavRecordStore store, NavRecordQuery query) {
        return query.apply(store.list());
    }
}
