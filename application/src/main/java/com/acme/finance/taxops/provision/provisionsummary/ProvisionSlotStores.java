package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionSlotStores {
    private ProvisionSlotStores() {}

    public static ProvisionSlotStore newMemoryProvisionSlotStore() {
        return new MemoryProvisionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionSlotStore newCachedProvisionSlotStore(ProvisionSlotStore inner, int ttl, Clock clock) {
        return new CachedProvisionSlotStore(inner, Caches.<ProvisionSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionSlot> findProvisionSlots(ProvisionSlotStore store, ProvisionSlotQuery query) {
        return query.apply(store.list());
    }
}
