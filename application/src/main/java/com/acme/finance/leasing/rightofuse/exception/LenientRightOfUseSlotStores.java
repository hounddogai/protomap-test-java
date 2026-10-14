package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRightOfUseSlotStores {
    private LenientRightOfUseSlotStores() {}

    public static LenientRightOfUseSlotStore newMemoryLenientRightOfUseSlotStore() {
        return new MemoryLenientRightOfUseSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRightOfUseSlotStore newCachedLenientRightOfUseSlotStore(LenientRightOfUseSlotStore inner, int ttl, Clock clock) {
        return new CachedLenientRightOfUseSlotStore(
                inner,
                Caches.<LenientRightOfUseSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientRightOfUseSlot> findLenientRightOfUseSlots(LenientRightOfUseSlotStore store, LenientRightOfUseSlotQuery query) {
        return query.apply(store.list());
    }
}
