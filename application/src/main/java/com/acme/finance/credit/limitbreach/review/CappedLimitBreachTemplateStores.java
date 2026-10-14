package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedLimitBreachTemplateStores {
    private CappedLimitBreachTemplateStores() {}

    public static CappedLimitBreachTemplateStore newMemoryCappedLimitBreachTemplateStore() {
        return new MemoryCappedLimitBreachTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedLimitBreachTemplateStore newCachedCappedLimitBreachTemplateStore(CappedLimitBreachTemplateStore inner, int ttl, Clock clock) {
        return new CachedCappedLimitBreachTemplateStore(
                inner,
                Caches.<CappedLimitBreachTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedLimitBreachTemplate> findCappedLimitBreachTemplates(CappedLimitBreachTemplateStore store, CappedLimitBreachTemplateQuery query) {
        return query.apply(store.list());
    }
}
