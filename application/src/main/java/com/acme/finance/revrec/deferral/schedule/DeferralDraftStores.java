package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralDraftStores {
    private DeferralDraftStores() {}

    public static DeferralDraftStore newMemoryDeferralDraftStore() {
        return new MemoryDeferralDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralDraftStore newCachedDeferralDraftStore(DeferralDraftStore inner, int ttl, Clock clock) {
        return new CachedDeferralDraftStore(inner, Caches.<DeferralDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DeferralDraft> findDeferralDrafts(DeferralDraftStore store, DeferralDraftQuery query) {
        return query.apply(store.list());
    }
}
