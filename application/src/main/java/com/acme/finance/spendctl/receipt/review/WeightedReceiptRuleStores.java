package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedReceiptRuleStores {
    private WeightedReceiptRuleStores() {}

    public static WeightedReceiptRuleStore newMemoryWeightedReceiptRuleStore() {
        return new MemoryWeightedReceiptRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedReceiptRuleStore newCachedWeightedReceiptRuleStore(WeightedReceiptRuleStore inner, int ttl, Clock clock) {
        return new CachedWeightedReceiptRuleStore(
                inner,
                Caches.<WeightedReceiptRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedReceiptRule> findWeightedReceiptRules(WeightedReceiptRuleStore store, WeightedReceiptRuleQuery query) {
        return query.apply(store.list());
    }
}
