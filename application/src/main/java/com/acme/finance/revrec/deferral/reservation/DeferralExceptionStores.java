package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralExceptionStores {
    private DeferralExceptionStores() {}

    public static DeferralExceptionStore newMemoryDeferralExceptionStore() {
        return new MemoryDeferralExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralExceptionStore newCachedDeferralExceptionStore(DeferralExceptionStore inner, int ttl, Clock clock) {
        return new CachedDeferralExceptionStore(inner, Caches.<DeferralException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DeferralException> findDeferralExceptions(DeferralExceptionStore store, DeferralExceptionQuery query) {
        return query.apply(store.list());
    }
}
