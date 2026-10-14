package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDeferralDraftStores {
    private PendingDeferralDraftStores() {}

    public static PendingDeferralDraftStore newMemoryPendingDeferralDraftStore() {
        return new MemoryPendingDeferralDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDeferralDraftStore newCachedPendingDeferralDraftStore(PendingDeferralDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingDeferralDraftStore(
                inner,
                Caches.<PendingDeferralDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingDeferralDraft> findPendingDeferralDrafts(PendingDeferralDraftStore store, PendingDeferralDraftQuery query) {
        return query.apply(store.list());
    }
}
