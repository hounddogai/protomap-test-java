package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPlanVersionRuleStores {
    private TieredPlanVersionRuleStores() {}

    public static TieredPlanVersionRuleStore newMemoryTieredPlanVersionRuleStore() {
        return new MemoryTieredPlanVersionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPlanVersionRuleStore newCachedTieredPlanVersionRuleStore(TieredPlanVersionRuleStore inner, int ttl, Clock clock) {
        return new CachedTieredPlanVersionRuleStore(
                inner,
                Caches.<TieredPlanVersionRule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredPlanVersionRule> findTieredPlanVersionRules(TieredPlanVersionRuleStore store, TieredPlanVersionRuleQuery query) {
        return query.apply(store.list());
    }
}
