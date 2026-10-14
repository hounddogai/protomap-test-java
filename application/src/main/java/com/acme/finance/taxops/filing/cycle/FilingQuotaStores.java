package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingQuotaStores {
    private FilingQuotaStores() {}

    public static FilingQuotaStore newMemoryFilingQuotaStore() {
        return new MemoryFilingQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingQuotaStore newCachedFilingQuotaStore(FilingQuotaStore inner, int ttl, Clock clock) {
        return new CachedFilingQuotaStore(inner, Caches.<FilingQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingQuota> findFilingQuotas(FilingQuotaStore store, FilingQuotaQuery query) {
        return query.apply(store.list());
    }
}
