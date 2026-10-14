package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPurchaseCardTemplateStores {
    private ManualPurchaseCardTemplateStores() {}

    public static ManualPurchaseCardTemplateStore newMemoryManualPurchaseCardTemplateStore() {
        return new MemoryManualPurchaseCardTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPurchaseCardTemplateStore newCachedManualPurchaseCardTemplateStore(ManualPurchaseCardTemplateStore inner, int ttl, Clock clock) {
        return new CachedManualPurchaseCardTemplateStore(
                inner,
                Caches.<ManualPurchaseCardTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualPurchaseCardTemplate> findManualPurchaseCardTemplates(ManualPurchaseCardTemplateStore store, ManualPurchaseCardTemplateQuery query) {
        return query.apply(store.list());
    }
}
