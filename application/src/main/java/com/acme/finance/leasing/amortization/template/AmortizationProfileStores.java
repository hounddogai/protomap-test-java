package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationProfileStores {
    private AmortizationProfileStores() {}

    public static AmortizationProfileStore newMemoryAmortizationProfileStore() {
        return new MemoryAmortizationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationProfileStore newCachedAmortizationProfileStore(AmortizationProfileStore inner, int ttl, Clock clock) {
        return new CachedAmortizationProfileStore(
                inner,
                Caches.<AmortizationProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationProfile> findAmortizationProfiles(AmortizationProfileStore store, AmortizationProfileQuery query) {
        return query.apply(store.list());
    }
}
