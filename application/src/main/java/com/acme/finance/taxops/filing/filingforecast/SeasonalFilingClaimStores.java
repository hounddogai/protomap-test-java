package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFilingClaimStores {
    private SeasonalFilingClaimStores() {}

    public static SeasonalFilingClaimStore newMemorySeasonalFilingClaimStore() {
        return new MemorySeasonalFilingClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFilingClaimStore newCachedSeasonalFilingClaimStore(SeasonalFilingClaimStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFilingClaimStore(inner, Caches.<SeasonalFilingClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SeasonalFilingClaim> findSeasonalFilingClaims(SeasonalFilingClaimStore store, SeasonalFilingClaimQuery query) {
        return query.apply(store.list());
    }
}
