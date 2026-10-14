package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingTemplateStores {
    private BillingTemplateStores() {}

    public static BillingTemplateStore newMemoryBillingTemplateStore() {
        return new MemoryBillingTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingTemplateStore newCachedBillingTemplateStore(BillingTemplateStore inner, int ttl, Clock clock) {
        return new CachedBillingTemplateStore(inner, Caches.<BillingTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingTemplate> findBillingTemplates(BillingTemplateStore store, BillingTemplateQuery query) {
        return query.apply(store.list());
    }
}
