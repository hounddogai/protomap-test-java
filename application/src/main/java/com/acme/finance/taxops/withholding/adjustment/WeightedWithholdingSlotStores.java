package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedWithholdingSlotStores {
    private WeightedWithholdingSlotStores() {}

    public static WeightedWithholdingSlotStore newMemoryWeightedWithholdingSlotStore() {
        return new MemoryWeightedWithholdingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedWithholdingSlotStore newCachedWeightedWithholdingSlotStore(WeightedWithholdingSlotStore inner, int ttl, Clock clock) {
        return new CachedWeightedWithholdingSlotStore(
                inner,
                Caches.<WeightedWithholdingSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedWithholdingSlot> findWeightedWithholdingSlots(WeightedWithholdingSlotStore store, WeightedWithholdingSlotQuery query) {
        return query.apply(store.list());
    }
}
