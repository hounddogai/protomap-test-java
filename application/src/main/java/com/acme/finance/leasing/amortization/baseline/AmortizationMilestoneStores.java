package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationMilestoneStores {
    private AmortizationMilestoneStores() {}

    public static AmortizationMilestoneStore newMemoryAmortizationMilestoneStore() {
        return new MemoryAmortizationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationMilestoneStore newCachedAmortizationMilestoneStore(AmortizationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedAmortizationMilestoneStore(
                inner,
                Caches.<AmortizationMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationMilestone> findAmortizationMilestones(AmortizationMilestoneStore store, AmortizationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
