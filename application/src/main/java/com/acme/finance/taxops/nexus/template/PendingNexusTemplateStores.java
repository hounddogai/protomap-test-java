package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingNexusTemplateStores {
    private PendingNexusTemplateStores() {}

    public static PendingNexusTemplateStore newMemoryPendingNexusTemplateStore() {
        return new MemoryPendingNexusTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingNexusTemplateStore newCachedPendingNexusTemplateStore(PendingNexusTemplateStore inner, int ttl, Clock clock) {
        return new CachedPendingNexusTemplateStore(
                inner,
                Caches.<PendingNexusTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingNexusTemplate> findPendingNexusTemplates(PendingNexusTemplateStore store, PendingNexusTemplateQuery query) {
        return query.apply(store.list());
    }
}
