package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackProvisionRecordStores {
    private FallbackProvisionRecordStores() {}

    public static FallbackProvisionRecordStore newMemoryFallbackProvisionRecordStore() {
        return new MemoryFallbackProvisionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackProvisionRecordStore newCachedFallbackProvisionRecordStore(FallbackProvisionRecordStore inner, int ttl, Clock clock) {
        return new CachedFallbackProvisionRecordStore(
                inner,
                Caches.<FallbackProvisionRecord>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackProvisionRecord> findFallbackProvisionRecords(FallbackProvisionRecordStore store, FallbackProvisionRecordQuery query) {
        return query.apply(store.list());
    }
}
