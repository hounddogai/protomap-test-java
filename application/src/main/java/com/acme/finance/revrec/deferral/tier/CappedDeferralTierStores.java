package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDeferralTierStores {
    private CappedDeferralTierStores() {}

    public static CappedDeferralTierStore newMemoryCappedDeferralTierStore() {
        return new MemoryCappedDeferralTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDeferralTierStore newCachedCappedDeferralTierStore(CappedDeferralTierStore inner, int ttl, Clock clock) {
        return new CachedCappedDeferralTierStore(inner, Caches.<CappedDeferralTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CappedDeferralTier> findCappedDeferralTiers(CappedDeferralTierStore store, CappedDeferralTierQuery query) {
        return query.apply(store.list());
    }
}
