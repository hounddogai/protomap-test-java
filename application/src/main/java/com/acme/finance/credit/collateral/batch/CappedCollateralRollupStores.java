package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedCollateralRollupStores {
    private CappedCollateralRollupStores() {}

    public static CappedCollateralRollupStore newMemoryCappedCollateralRollupStore() {
        return new MemoryCappedCollateralRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedCollateralRollupStore newCachedCappedCollateralRollupStore(CappedCollateralRollupStore inner, int ttl, Clock clock) {
        return new CachedCappedCollateralRollupStore(
                inner,
                Caches.<CappedCollateralRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedCollateralRollup> findCappedCollateralRollups(CappedCollateralRollupStore store, CappedCollateralRollupQuery query) {
        return query.apply(store.list());
    }
}
