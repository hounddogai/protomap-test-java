package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRenewalProfileStores {
    private LenientRenewalProfileStores() {}

    public static LenientRenewalProfileStore newMemoryLenientRenewalProfileStore() {
        return new MemoryLenientRenewalProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRenewalProfileStore newCachedLenientRenewalProfileStore(LenientRenewalProfileStore inner, int ttl, Clock clock) {
        return new CachedLenientRenewalProfileStore(
                inner,
                Caches.<LenientRenewalProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientRenewalProfile> findLenientRenewalProfiles(LenientRenewalProfileStore store, LenientRenewalProfileQuery query) {
        return query.apply(store.list());
    }
}
