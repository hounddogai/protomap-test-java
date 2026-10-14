package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalProfileStores {
    private RenewalProfileStores() {}

    public static RenewalProfileStore newMemoryRenewalProfileStore() {
        return new MemoryRenewalProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalProfileStore newCachedRenewalProfileStore(RenewalProfileStore inner, int ttl, Clock clock) {
        return new CachedRenewalProfileStore(inner, Caches.<RenewalProfile>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalProfile> findRenewalProfiles(RenewalProfileStore store, RenewalProfileQuery query) {
        return query.apply(store.list());
    }
}
