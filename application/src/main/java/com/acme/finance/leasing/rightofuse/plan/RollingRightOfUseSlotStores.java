package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRightOfUseSlotStores {
    private RollingRightOfUseSlotStores() {}

    public static RollingRightOfUseSlotStore newMemoryRollingRightOfUseSlotStore() {
        return new MemoryRollingRightOfUseSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRightOfUseSlotStore newCachedRollingRightOfUseSlotStore(RollingRightOfUseSlotStore inner, int ttl, Clock clock) {
        return new CachedRollingRightOfUseSlotStore(
                inner,
                Caches.<RollingRightOfUseSlot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingRightOfUseSlot> findRollingRightOfUseSlots(RollingRightOfUseSlotStore store, RollingRightOfUseSlotQuery query) {
        return query.apply(store.list());
    }
}
