package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionRecordStores {
    private ProvisionRecordStores() {}

    public static ProvisionRecordStore newMemoryProvisionRecordStore() {
        return new MemoryProvisionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionRecordStore newCachedProvisionRecordStore(ProvisionRecordStore inner, int ttl, Clock clock) {
        return new CachedProvisionRecordStore(inner, Caches.<ProvisionRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ProvisionRecord> findProvisionRecords(ProvisionRecordStore store, ProvisionRecordQuery query) {
        return query.apply(store.list());
    }
}
