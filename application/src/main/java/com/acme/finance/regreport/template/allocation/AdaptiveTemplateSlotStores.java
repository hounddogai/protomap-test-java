package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveTemplateSlotStores {
    private AdaptiveTemplateSlotStores() {}

    public static AdaptiveTemplateSlotStore newMemoryAdaptiveTemplateSlotStore() {
        return new MemoryAdaptiveTemplateSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveTemplateSlotStore newCachedAdaptiveTemplateSlotStore(AdaptiveTemplateSlotStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveTemplateSlotStore(
                inner,
                Caches.<AdaptiveTemplateSlot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveTemplateSlot> findAdaptiveTemplateSlots(AdaptiveTemplateSlotStore store, AdaptiveTemplateSlotQuery query) {
        return query.apply(store.list());
    }
}
