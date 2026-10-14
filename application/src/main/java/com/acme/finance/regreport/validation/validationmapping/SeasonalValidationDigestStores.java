package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalValidationDigestStores {
    private SeasonalValidationDigestStores() {}

    public static SeasonalValidationDigestStore newMemorySeasonalValidationDigestStore() {
        return new MemorySeasonalValidationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalValidationDigestStore newCachedSeasonalValidationDigestStore(SeasonalValidationDigestStore inner, int ttl, Clock clock) {
        return new CachedSeasonalValidationDigestStore(
                inner,
                Caches.<SeasonalValidationDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalValidationDigest> findSeasonalValidationDigests(SeasonalValidationDigestStore store, SeasonalValidationDigestQuery query) {
        return query.apply(store.list());
    }
}
