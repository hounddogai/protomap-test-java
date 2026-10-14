package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTemplateOverrideStores {
    private PendingTemplateOverrideStores() {}

    public static PendingTemplateOverrideStore newMemoryPendingTemplateOverrideStore() {
        return new MemoryPendingTemplateOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTemplateOverrideStore newCachedPendingTemplateOverrideStore(PendingTemplateOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingTemplateOverrideStore(
                inner,
                Caches.<PendingTemplateOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingTemplateOverride> findPendingTemplateOverrides(PendingTemplateOverrideStore store, PendingTemplateOverrideQuery query) {
        return query.apply(store.list());
    }
}
