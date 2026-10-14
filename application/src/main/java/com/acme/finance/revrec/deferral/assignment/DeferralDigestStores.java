package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralDigestStores {
    private DeferralDigestStores() {}

    public static DeferralDigestStore newMemoryDeferralDigestStore() {
        return new MemoryDeferralDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralDigestStore newCachedDeferralDigestStore(DeferralDigestStore inner, int ttl, Clock clock) {
        return new CachedDeferralDigestStore(inner, Caches.<DeferralDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DeferralDigest> findDeferralDigests(DeferralDigestStore store, DeferralDigestQuery query) {
        return query.apply(store.list());
    }
}
