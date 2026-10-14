package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptTemplateStores {
    private ReceiptTemplateStores() {}

    public static ReceiptTemplateStore newMemoryReceiptTemplateStore() {
        return new MemoryReceiptTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptTemplateStore newCachedReceiptTemplateStore(ReceiptTemplateStore inner, int ttl, Clock clock) {
        return new CachedReceiptTemplateStore(inner, Caches.<ReceiptTemplate>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptTemplate> findReceiptTemplates(ReceiptTemplateStore store, ReceiptTemplateQuery query) {
        return query.apply(store.list());
    }
}
