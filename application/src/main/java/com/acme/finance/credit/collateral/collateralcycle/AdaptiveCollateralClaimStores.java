package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCollateralClaimStores {
    private AdaptiveCollateralClaimStores() {}

    public static AdaptiveCollateralClaimStore newMemoryAdaptiveCollateralClaimStore() {
        return new MemoryAdaptiveCollateralClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCollateralClaimStore newCachedAdaptiveCollateralClaimStore(AdaptiveCollateralClaimStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCollateralClaimStore(
                inner,
                Caches.<AdaptiveCollateralClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCollateralClaim> findAdaptiveCollateralClaims(AdaptiveCollateralClaimStore store, AdaptiveCollateralClaimQuery query) {
        return query.apply(store.list());
    }
}
