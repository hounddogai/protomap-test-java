package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallTemplateStores {
    private CapitalCallTemplateStores() {}

    public static CapitalCallTemplateStore newMemoryCapitalCallTemplateStore() {
        return new MemoryCapitalCallTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallTemplateStore newCachedCapitalCallTemplateStore(CapitalCallTemplateStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallTemplateStore(
                inner,
                Caches.<CapitalCallTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallTemplate> findCapitalCallTemplates(CapitalCallTemplateStore store, CapitalCallTemplateQuery query) {
        return query.apply(store.list());
    }
}
