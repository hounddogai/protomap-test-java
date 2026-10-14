package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalReceiptRuleStores {
    private RegionalReceiptRuleStores() {}

    public static RegionalReceiptRuleStore newMemoryRegionalReceiptRuleStore() {
        return new MemoryRegionalReceiptRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalReceiptRuleStore newCachedRegionalReceiptRuleStore(RegionalReceiptRuleStore inner, int ttl, Clock clock) {
        return new CachedRegionalReceiptRuleStore(
                inner,
                Caches.<RegionalReceiptRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalReceiptRule> findRegionalReceiptRules(RegionalReceiptRuleStore store, RegionalReceiptRuleQuery query) {
        return query.apply(store.list());
    }
}
