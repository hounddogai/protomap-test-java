package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralRequestStores {
    private DeferralRequestStores() {}

    public static DeferralRequestStore newMemoryDeferralRequestStore() {
        return new MemoryDeferralRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralRequestStore newCachedDeferralRequestStore(DeferralRequestStore inner, int ttl, Clock clock) {
        return new CachedDeferralRequestStore(inner, Caches.<DeferralRequest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralRequest> findDeferralRequests(DeferralRequestStore store, DeferralRequestQuery query) {
        return query.apply(store.list());
    }
}
