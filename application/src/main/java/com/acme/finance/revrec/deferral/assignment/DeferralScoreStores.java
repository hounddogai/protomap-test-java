package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralScoreStores {
    private DeferralScoreStores() {}

    public static DeferralScoreStore newMemoryDeferralScoreStore() {
        return new MemoryDeferralScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralScoreStore newCachedDeferralScoreStore(DeferralScoreStore inner, int ttl, Clock clock) {
        return new CachedDeferralScoreStore(inner, Caches.<DeferralScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DeferralScore> findDeferralScores(DeferralScoreStore store, DeferralScoreQuery query) {
        return query.apply(store.list());
    }
}
