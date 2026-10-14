package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateAdjustmentStores {
    private TemplateAdjustmentStores() {}

    public static TemplateAdjustmentStore newMemoryTemplateAdjustmentStore() {
        return new MemoryTemplateAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateAdjustmentStore newCachedTemplateAdjustmentStore(TemplateAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedTemplateAdjustmentStore(inner, Caches.<TemplateAdjustment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateAdjustment> findTemplateAdjustments(TemplateAdjustmentStore store, TemplateAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
