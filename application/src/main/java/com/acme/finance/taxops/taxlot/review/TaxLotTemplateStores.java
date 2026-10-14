package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotTemplateStores {
    private TaxLotTemplateStores() {}

    public static TaxLotTemplateStore newMemoryTaxLotTemplateStore() {
        return new MemoryTaxLotTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotTemplateStore newCachedTaxLotTemplateStore(TaxLotTemplateStore inner, int ttl, Clock clock) {
        return new CachedTaxLotTemplateStore(inner, Caches.<TaxLotTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxLotTemplate> findTaxLotTemplates(TaxLotTemplateStore store, TaxLotTemplateQuery query) {
        return query.apply(store.list());
    }
}
