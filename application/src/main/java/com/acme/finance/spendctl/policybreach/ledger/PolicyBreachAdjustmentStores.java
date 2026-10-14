package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachAdjustmentStores {
    private PolicyBreachAdjustmentStores() {}

    public static PolicyBreachAdjustmentStore newMemoryPolicyBreachAdjustmentStore() {
        return new MemoryPolicyBreachAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachAdjustmentStore newCachedPolicyBreachAdjustmentStore(PolicyBreachAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachAdjustmentStore(
                inner,
                Caches.<PolicyBreachAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachAdjustment> findPolicyBreachAdjustments(PolicyBreachAdjustmentStore store, PolicyBreachAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
