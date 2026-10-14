package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachDraftStores {
    private LimitBreachDraftStores() {}

    public static LimitBreachDraftStore newMemoryLimitBreachDraftStore() {
        return new MemoryLimitBreachDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachDraftStore newCachedLimitBreachDraftStore(LimitBreachDraftStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachDraftStore(inner, Caches.<LimitBreachDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LimitBreachDraft> findLimitBreachDrafts(LimitBreachDraftStore store, LimitBreachDraftQuery query) {
        return query.apply(store.list());
    }
}
