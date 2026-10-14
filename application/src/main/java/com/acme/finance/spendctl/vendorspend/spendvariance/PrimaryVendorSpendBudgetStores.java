package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVendorSpendBudgetStores {
    private PrimaryVendorSpendBudgetStores() {}

    public static PrimaryVendorSpendBudgetStore newMemoryPrimaryVendorSpendBudgetStore() {
        return new MemoryPrimaryVendorSpendBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVendorSpendBudgetStore newCachedPrimaryVendorSpendBudgetStore(PrimaryVendorSpendBudgetStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVendorSpendBudgetStore(
                inner,
                Caches.<PrimaryVendorSpendBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVendorSpendBudget> findPrimaryVendorSpendBudgets(PrimaryVendorSpendBudgetStore store, PrimaryVendorSpendBudgetQuery query) {
        return query.apply(store.list());
    }
}
