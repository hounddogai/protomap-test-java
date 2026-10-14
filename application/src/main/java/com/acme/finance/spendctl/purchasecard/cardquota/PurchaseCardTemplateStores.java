package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardTemplateStores {
    private PurchaseCardTemplateStores() {}

    public static PurchaseCardTemplateStore newMemoryPurchaseCardTemplateStore() {
        return new MemoryPurchaseCardTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardTemplateStore newCachedPurchaseCardTemplateStore(PurchaseCardTemplateStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardTemplateStore(
                inner,
                Caches.<PurchaseCardTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardTemplate> findPurchaseCardTemplates(PurchaseCardTemplateStore store, PurchaseCardTemplateQuery query) {
        return query.apply(store.list());
    }
}
