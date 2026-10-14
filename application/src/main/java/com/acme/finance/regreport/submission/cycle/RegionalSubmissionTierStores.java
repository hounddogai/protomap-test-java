package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalSubmissionTierStores {
    private RegionalSubmissionTierStores() {}

    public static RegionalSubmissionTierStore newMemoryRegionalSubmissionTierStore() {
        return new MemoryRegionalSubmissionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalSubmissionTierStore newCachedRegionalSubmissionTierStore(RegionalSubmissionTierStore inner, int ttl, Clock clock) {
        return new CachedRegionalSubmissionTierStore(
                inner,
                Caches.<RegionalSubmissionTier>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalSubmissionTier> findRegionalSubmissionTiers(RegionalSubmissionTierStore store, RegionalSubmissionTierQuery query) {
        return query.apply(store.list());
    }
}
