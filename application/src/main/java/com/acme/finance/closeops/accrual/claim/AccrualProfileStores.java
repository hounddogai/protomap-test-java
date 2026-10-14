package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualProfileStores {
    private AccrualProfileStores() {}

    public static AccrualProfileStore newMemoryAccrualProfileStore() {
        return new MemoryAccrualProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualProfileStore newCachedAccrualProfileStore(AccrualProfileStore inner, int ttl, Clock clock) {
        return new CachedAccrualProfileStore(inner, Caches.<AccrualProfile>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualProfile> findAccrualProfiles(AccrualProfileStore store, AccrualProfileQuery query) {
        return query.apply(store.list());
    }
}
