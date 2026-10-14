package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTemplateDraftStores {
    private PendingTemplateDraftStores() {}

    public static PendingTemplateDraftStore newMemoryPendingTemplateDraftStore() {
        return new MemoryPendingTemplateDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTemplateDraftStore newCachedPendingTemplateDraftStore(PendingTemplateDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingTemplateDraftStore(
                inner,
                Caches.<PendingTemplateDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingTemplateDraft> findPendingTemplateDrafts(PendingTemplateDraftStore store, PendingTemplateDraftQuery query) {
        return query.apply(store.list());
    }
}
