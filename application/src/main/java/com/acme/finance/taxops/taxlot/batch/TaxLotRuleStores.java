package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotRuleStores {
    private TaxLotRuleStores() {}

    public static TaxLotRuleStore newMemoryTaxLotRuleStore() {
        return new MemoryTaxLotRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotRuleStore newCachedTaxLotRuleStore(TaxLotRuleStore inner, int ttl, Clock clock) {
        return new CachedTaxLotRuleStore(inner, Caches.<TaxLotRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotRule> findTaxLotRules(TaxLotRuleStore store, TaxLotRuleQuery query) {
        return query.apply(store.list());
    }
}
