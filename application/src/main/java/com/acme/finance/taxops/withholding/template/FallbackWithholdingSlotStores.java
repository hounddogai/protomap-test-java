package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackWithholdingSlotStores {
    private FallbackWithholdingSlotStores() {}

    public static FallbackWithholdingSlotStore newMemoryFallbackWithholdingSlotStore() {
        return new MemoryFallbackWithholdingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackWithholdingSlotStore newCachedFallbackWithholdingSlotStore(FallbackWithholdingSlotStore inner, int ttl, Clock clock) {
        return new CachedFallbackWithholdingSlotStore(
                inner,
                Caches.<FallbackWithholdingSlot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackWithholdingSlot> findFallbackWithholdingSlots(FallbackWithholdingSlotStore store, FallbackWithholdingSlotQuery query) {
        return query.apply(store.list());
    }
}
