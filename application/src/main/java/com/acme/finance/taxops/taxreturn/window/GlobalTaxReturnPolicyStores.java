package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalTaxReturnPolicyStores {
    private GlobalTaxReturnPolicyStores() {}

    public static GlobalTaxReturnPolicyStore newMemoryGlobalTaxReturnPolicyStore() {
        return new MemoryGlobalTaxReturnPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalTaxReturnPolicyStore newCachedGlobalTaxReturnPolicyStore(GlobalTaxReturnPolicyStore inner, int ttl, Clock clock) {
        return new CachedGlobalTaxReturnPolicyStore(
                inner,
                Caches.<GlobalTaxReturnPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalTaxReturnPolicy> findGlobalTaxReturnPolicies(GlobalTaxReturnPolicyStore store, GlobalTaxReturnPolicyQuery query) {
        return query.apply(store.list());
    }
}
