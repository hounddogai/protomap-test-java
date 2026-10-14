package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryReceiptRuleStores {
    private PrimaryReceiptRuleStores() {}

    public static PrimaryReceiptRuleStore newMemoryPrimaryReceiptRuleStore() {
        return new MemoryPrimaryReceiptRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryReceiptRuleStore newCachedPrimaryReceiptRuleStore(PrimaryReceiptRuleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryReceiptRuleStore(inner, Caches.<PrimaryReceiptRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PrimaryReceiptRule> findPrimaryReceiptRules(PrimaryReceiptRuleStore store, PrimaryReceiptRuleQuery query) {
        return query.apply(store.list());
    }
}
