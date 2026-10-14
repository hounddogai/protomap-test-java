package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPlanVersionDraftStores {
    private LegacyPlanVersionDraftStores() {}

    public static LegacyPlanVersionDraftStore newMemoryLegacyPlanVersionDraftStore() {
        return new MemoryLegacyPlanVersionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPlanVersionDraftStore newCachedLegacyPlanVersionDraftStore(LegacyPlanVersionDraftStore inner, int ttl, Clock clock) {
        return new CachedLegacyPlanVersionDraftStore(
                inner,
                Caches.<LegacyPlanVersionDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPlanVersionDraft> findLegacyPlanVersionDrafts(LegacyPlanVersionDraftStore store, LegacyPlanVersionDraftQuery query) {
        return query.apply(store.list());
    }
}
