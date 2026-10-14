package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictWithholdingSlotStores {
    private StrictWithholdingSlotStores() {}

    public static StrictWithholdingSlotStore newMemoryStrictWithholdingSlotStore() {
        return new MemoryStrictWithholdingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictWithholdingSlotStore newCachedStrictWithholdingSlotStore(StrictWithholdingSlotStore inner, int ttl, Clock clock) {
        return new CachedStrictWithholdingSlotStore(
                inner,
                Caches.<StrictWithholdingSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictWithholdingSlot> findStrictWithholdingSlots(StrictWithholdingSlotStore store, StrictWithholdingSlotQuery query) {
        return query.apply(store.list());
    }
}
