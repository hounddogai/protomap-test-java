package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationGroupStores {
    private AmortizationGroupStores() {}

    public static AmortizationGroupStore newMemoryAmortizationGroupStore() {
        return new MemoryAmortizationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationGroupStore newCachedAmortizationGroupStore(AmortizationGroupStore inner, int ttl, Clock clock) {
        return new CachedAmortizationGroupStore(inner, Caches.<AmortizationGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AmortizationGroup> findAmortizationGroups(AmortizationGroupStore store, AmortizationGroupQuery query) {
        return query.apply(store.list());
    }
}
