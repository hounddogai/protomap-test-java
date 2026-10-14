package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualTemplateStores {
    private AccrualTemplateStores() {}

    public static AccrualTemplateStore newMemoryAccrualTemplateStore() {
        return new MemoryAccrualTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualTemplateStore newCachedAccrualTemplateStore(AccrualTemplateStore inner, int ttl, Clock clock) {
        return new CachedAccrualTemplateStore(inner, Caches.<AccrualTemplate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AccrualTemplate> findAccrualTemplates(AccrualTemplateStore store, AccrualTemplateQuery query) {
        return query.apply(store.list());
    }
}
