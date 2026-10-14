package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCollateralRequestStores {
    private LegacyCollateralRequestStores() {}

    public static LegacyCollateralRequestStore newMemoryLegacyCollateralRequestStore() {
        return new MemoryLegacyCollateralRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCollateralRequestStore newCachedLegacyCollateralRequestStore(LegacyCollateralRequestStore inner, int ttl, Clock clock) {
        return new CachedLegacyCollateralRequestStore(
                inner,
                Caches.<LegacyCollateralRequest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCollateralRequest> findLegacyCollateralRequests(LegacyCollateralRequestStore store, LegacyCollateralRequestQuery query) {
        return query.apply(store.list());
    }
}
