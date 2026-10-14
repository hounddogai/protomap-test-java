package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanDraftStores {
    private HeadcountPlanDraftStores() {}

    public static HeadcountPlanDraftStore newMemoryHeadcountPlanDraftStore() {
        return new MemoryHeadcountPlanDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanDraftStore newCachedHeadcountPlanDraftStore(HeadcountPlanDraftStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanDraftStore(inner, Caches.<HeadcountPlanDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanDraft> findHeadcountPlanDrafts(HeadcountPlanDraftStore store, HeadcountPlanDraftQuery query) {
        return query.apply(store.list());
    }
}
