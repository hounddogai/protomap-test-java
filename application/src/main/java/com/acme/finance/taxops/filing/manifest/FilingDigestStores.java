package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingDigestStores {
    private FilingDigestStores() {}

    public static FilingDigestStore newMemoryFilingDigestStore() {
        return new MemoryFilingDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingDigestStore newCachedFilingDigestStore(FilingDigestStore inner, int ttl, Clock clock) {
        return new CachedFilingDigestStore(inner, Caches.<FilingDigest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingDigest> findFilingDigests(FilingDigestStore store, FilingDigestQuery query) {
        return query.apply(store.list());
    }
}
