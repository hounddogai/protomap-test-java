package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptRuleStores {
    private ReceiptRuleStores() {}

    public static ReceiptRuleStore newMemoryReceiptRuleStore() {
        return new MemoryReceiptRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptRuleStore newCachedReceiptRuleStore(ReceiptRuleStore inner, int ttl, Clock clock) {
        return new CachedReceiptRuleStore(inner, Caches.<ReceiptRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ReceiptRule> findReceiptRules(ReceiptRuleStore store, ReceiptRuleQuery query) {
        return query.apply(store.list());
    }
}
