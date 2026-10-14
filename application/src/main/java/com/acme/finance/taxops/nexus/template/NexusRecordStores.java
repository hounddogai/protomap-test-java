package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusRecordStores {
    private NexusRecordStores() {}

    public static NexusRecordStore newMemoryNexusRecordStore() {
        return new MemoryNexusRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusRecordStore newCachedNexusRecordStore(NexusRecordStore inner, int ttl, Clock clock) {
        return new CachedNexusRecordStore(inner, Caches.<NexusRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NexusRecord> findNexusRecords(NexusRecordStore store, NexusRecordQuery query) {
        return query.apply(store.list());
    }
}
