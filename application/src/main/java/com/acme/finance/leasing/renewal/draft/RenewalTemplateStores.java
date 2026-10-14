package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalTemplateStores {
    private RenewalTemplateStores() {}

    public static RenewalTemplateStore newMemoryRenewalTemplateStore() {
        return new MemoryRenewalTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalTemplateStore newCachedRenewalTemplateStore(RenewalTemplateStore inner, int ttl, Clock clock) {
        return new CachedRenewalTemplateStore(inner, Caches.<RenewalTemplate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalTemplate> findRenewalTemplates(RenewalTemplateStore store, RenewalTemplateQuery query) {
        return query.apply(store.list());
    }
}
