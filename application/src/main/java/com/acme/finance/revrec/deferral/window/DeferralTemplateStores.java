package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralTemplateStores {
    private DeferralTemplateStores() {}

    public static DeferralTemplateStore newMemoryDeferralTemplateStore() {
        return new MemoryDeferralTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralTemplateStore newCachedDeferralTemplateStore(DeferralTemplateStore inner, int ttl, Clock clock) {
        return new CachedDeferralTemplateStore(inner, Caches.<DeferralTemplate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralTemplate> findDeferralTemplates(DeferralTemplateStore store, DeferralTemplateQuery query) {
        return query.apply(store.list());
    }
}
