package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryDeferralTierStores {
    private PrimaryDeferralTierStores() {}

    public static PrimaryDeferralTierStore newMemoryPrimaryDeferralTierStore() {
        return new MemoryPrimaryDeferralTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryDeferralTierStore newCachedPrimaryDeferralTierStore(PrimaryDeferralTierStore inner, int ttl, Clock clock) {
        return new CachedPrimaryDeferralTierStore(
                inner,
                Caches.<PrimaryDeferralTier>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryDeferralTier> findPrimaryDeferralTiers(PrimaryDeferralTierStore store, PrimaryDeferralTierQuery query) {
        return query.apply(store.list());
    }
}
