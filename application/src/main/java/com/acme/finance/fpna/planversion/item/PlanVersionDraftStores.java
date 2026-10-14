package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionDraftStores {
    private PlanVersionDraftStores() {}

    public static PlanVersionDraftStore newMemoryPlanVersionDraftStore() {
        return new MemoryPlanVersionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionDraftStore newCachedPlanVersionDraftStore(PlanVersionDraftStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionDraftStore(inner, Caches.<PlanVersionDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PlanVersionDraft> findPlanVersionDrafts(PlanVersionDraftStore store, PlanVersionDraftQuery query) {
        return query.apply(store.list());
    }
}
