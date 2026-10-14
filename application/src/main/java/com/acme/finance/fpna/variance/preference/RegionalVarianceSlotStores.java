package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalVarianceSlotStores {
    private RegionalVarianceSlotStores() {}

    public static RegionalVarianceSlotStore newMemoryRegionalVarianceSlotStore() {
        return new MemoryRegionalVarianceSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalVarianceSlotStore newCachedRegionalVarianceSlotStore(RegionalVarianceSlotStore inner, int ttl, Clock clock) {
        return new CachedRegionalVarianceSlotStore(
                inner,
                Caches.<RegionalVarianceSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalVarianceSlot> findRegionalVarianceSlots(RegionalVarianceSlotStore store, RegionalVarianceSlotQuery query) {
        return query.apply(store.list());
    }
}
