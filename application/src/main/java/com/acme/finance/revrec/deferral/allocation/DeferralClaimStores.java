package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralClaimStores {
    private DeferralClaimStores() {}

    public static DeferralClaimStore newMemoryDeferralClaimStore() {
        return new MemoryDeferralClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralClaimStore newCachedDeferralClaimStore(DeferralClaimStore inner, int ttl, Clock clock) {
        return new CachedDeferralClaimStore(inner, Caches.<DeferralClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralClaim> findDeferralClaims(DeferralClaimStore store, DeferralClaimQuery query) {
        return query.apply(store.list());
    }
}
