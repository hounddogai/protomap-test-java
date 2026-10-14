package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendBudgetStores {
    private VendorSpendBudgetStores() {}

    public static VendorSpendBudgetStore newMemoryVendorSpendBudgetStore() {
        return new MemoryVendorSpendBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendBudgetStore newCachedVendorSpendBudgetStore(VendorSpendBudgetStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendBudgetStore(inner, Caches.<VendorSpendBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendBudget> findVendorSpendBudgets(VendorSpendBudgetStore store, VendorSpendBudgetQuery query) {
        return query.apply(store.list());
    }
}
