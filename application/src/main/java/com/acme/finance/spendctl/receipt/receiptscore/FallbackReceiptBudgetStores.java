package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReceiptBudgetStores {
    private FallbackReceiptBudgetStores() {}

    public static FallbackReceiptBudgetStore newMemoryFallbackReceiptBudgetStore() {
        return new MemoryFallbackReceiptBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReceiptBudgetStore newCachedFallbackReceiptBudgetStore(FallbackReceiptBudgetStore inner, int ttl, Clock clock) {
        return new CachedFallbackReceiptBudgetStore(
                inner,
                Caches.<FallbackReceiptBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReceiptBudget> findFallbackReceiptBudgets(FallbackReceiptBudgetStore store, FallbackReceiptBudgetQuery query) {
        return query.apply(store.list());
    }
}
