package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnDigestStores {
    private StatutoryReturnDigestStores() {}

    public static StatutoryReturnDigestStore newMemoryStatutoryReturnDigestStore() {
        return new MemoryStatutoryReturnDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnDigestStore newCachedStatutoryReturnDigestStore(StatutoryReturnDigestStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnDigestStore(
                inner,
                Caches.<StatutoryReturnDigest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnDigest> findStatutoryReturnDigests(StatutoryReturnDigestStore store, StatutoryReturnDigestQuery query) {
        return query.apply(store.list());
    }
}
