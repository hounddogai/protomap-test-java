package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendRuleStores {
    private VendorSpendRuleStores() {}

    public static VendorSpendRuleStore newMemoryVendorSpendRuleStore() {
        return new MemoryVendorSpendRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendRuleStore newCachedVendorSpendRuleStore(VendorSpendRuleStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendRuleStore(inner, Caches.<VendorSpendRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VendorSpendRule> findVendorSpendRules(VendorSpendRuleStore store, VendorSpendRuleQuery query) {
        return query.apply(store.list());
    }
}
