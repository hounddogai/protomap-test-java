package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientWithholdingSlotStores {
    private LenientWithholdingSlotStores() {}

    public static LenientWithholdingSlotStore newMemoryLenientWithholdingSlotStore() {
        return new MemoryLenientWithholdingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientWithholdingSlotStore newCachedLenientWithholdingSlotStore(LenientWithholdingSlotStore inner, int ttl, Clock clock) {
        return new CachedLenientWithholdingSlotStore(
                inner,
                Caches.<LenientWithholdingSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientWithholdingSlot> findLenientWithholdingSlots(LenientWithholdingSlotStore store, LenientWithholdingSlotQuery query) {
        return query.apply(store.list());
    }
}
