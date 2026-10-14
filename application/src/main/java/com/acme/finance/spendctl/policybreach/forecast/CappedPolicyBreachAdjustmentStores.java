package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPolicyBreachAdjustmentStores {
    private CappedPolicyBreachAdjustmentStores() {}

    public static CappedPolicyBreachAdjustmentStore newMemoryCappedPolicyBreachAdjustmentStore() {
        return new MemoryCappedPolicyBreachAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPolicyBreachAdjustmentStore newCachedCappedPolicyBreachAdjustmentStore(CappedPolicyBreachAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedCappedPolicyBreachAdjustmentStore(
                inner,
                Caches.<CappedPolicyBreachAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedPolicyBreachAdjustment> findCappedPolicyBreachAdjustments(CappedPolicyBreachAdjustmentStore store, CappedPolicyBreachAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
