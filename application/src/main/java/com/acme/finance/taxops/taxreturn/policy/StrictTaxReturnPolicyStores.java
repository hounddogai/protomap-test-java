package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxReturnPolicyStores {
    private StrictTaxReturnPolicyStores() {}

    public static StrictTaxReturnPolicyStore newMemoryStrictTaxReturnPolicyStore() {
        return new MemoryStrictTaxReturnPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxReturnPolicyStore newCachedStrictTaxReturnPolicyStore(StrictTaxReturnPolicyStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxReturnPolicyStore(
                inner,
                Caches.<StrictTaxReturnPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictTaxReturnPolicy> findStrictTaxReturnPolicies(StrictTaxReturnPolicyStore store, StrictTaxReturnPolicyQuery query) {
        return query.apply(store.list());
    }
}
