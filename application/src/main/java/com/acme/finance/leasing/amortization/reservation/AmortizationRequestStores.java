package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationRequestStores {
    private AmortizationRequestStores() {}

    public static AmortizationRequestStore newMemoryAmortizationRequestStore() {
        return new MemoryAmortizationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationRequestStore newCachedAmortizationRequestStore(AmortizationRequestStore inner, int ttl, Clock clock) {
        return new CachedAmortizationRequestStore(inner, Caches.<AmortizationRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationRequest> findAmortizationRequests(AmortizationRequestStore store, AmortizationRequestQuery query) {
        return query.apply(store.list());
    }
}
