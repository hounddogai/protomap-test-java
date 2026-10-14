package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingSlotStores {
    private WithholdingSlotStores() {}

    public static WithholdingSlotStore newMemoryWithholdingSlotStore() {
        return new MemoryWithholdingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingSlotStore newCachedWithholdingSlotStore(WithholdingSlotStore inner, int ttl, Clock clock) {
        return new CachedWithholdingSlotStore(inner, Caches.<WithholdingSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WithholdingSlot> findWithholdingSlots(WithholdingSlotStore store, WithholdingSlotQuery query) {
        return query.apply(store.list());
    }
}
