package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationDraftStores {
    private AmortizationDraftStores() {}

    public static AmortizationDraftStore newMemoryAmortizationDraftStore() {
        return new MemoryAmortizationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationDraftStore newCachedAmortizationDraftStore(AmortizationDraftStore inner, int ttl, Clock clock) {
        return new CachedAmortizationDraftStore(inner, Caches.<AmortizationDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AmortizationDraft> findAmortizationDrafts(AmortizationDraftStore store, AmortizationDraftQuery query) {
        return query.apply(store.list());
    }
}
