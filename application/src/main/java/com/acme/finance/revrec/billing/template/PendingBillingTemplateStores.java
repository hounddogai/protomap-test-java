package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingBillingTemplateStores {
    private PendingBillingTemplateStores() {}

    public static PendingBillingTemplateStore newMemoryPendingBillingTemplateStore() {
        return new MemoryPendingBillingTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingBillingTemplateStore newCachedPendingBillingTemplateStore(PendingBillingTemplateStore inner, int ttl, Clock clock) {
        return new CachedPendingBillingTemplateStore(
                inner,
                Caches.<PendingBillingTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingBillingTemplate> findPendingBillingTemplates(PendingBillingTemplateStore store, PendingBillingTemplateQuery query) {
        return query.apply(store.list());
    }
}
