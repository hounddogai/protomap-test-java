package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnTemplateStores {
    private TaxReturnTemplateStores() {}

    public static TaxReturnTemplateStore newMemoryTaxReturnTemplateStore() {
        return new MemoryTaxReturnTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnTemplateStore newCachedTaxReturnTemplateStore(TaxReturnTemplateStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnTemplateStore(inner, Caches.<TaxReturnTemplate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxReturnTemplate> findTaxReturnTemplates(TaxReturnTemplateStore store, TaxReturnTemplateQuery query) {
        return query.apply(store.list());
    }
}
