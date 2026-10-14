package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReceiptTemplateStores {
    private DefaultReceiptTemplateStores() {}

    public static DefaultReceiptTemplateStore newMemoryDefaultReceiptTemplateStore() {
        return new MemoryDefaultReceiptTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReceiptTemplateStore newCachedDefaultReceiptTemplateStore(DefaultReceiptTemplateStore inner, int ttl, Clock clock) {
        return new CachedDefaultReceiptTemplateStore(
                inner,
                Caches.<DefaultReceiptTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultReceiptTemplate> findDefaultReceiptTemplates(DefaultReceiptTemplateStore store, DefaultReceiptTemplateQuery query) {
        return query.apply(store.list());
    }
}
