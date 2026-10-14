package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredTaxLotTierStores {
    private TieredTaxLotTierStores() {}

    public static TieredTaxLotTierStore newMemoryTieredTaxLotTierStore() {
        return new MemoryTieredTaxLotTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredTaxLotTierStore newCachedTieredTaxLotTierStore(TieredTaxLotTierStore inner, int ttl, Clock clock) {
        return new CachedTieredTaxLotTierStore(inner, Caches.<TieredTaxLotTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TieredTaxLotTier> findTieredTaxLotTiers(TieredTaxLotTierStore store, TieredTaxLotTierQuery query) {
        return query.apply(store.list());
    }
}
