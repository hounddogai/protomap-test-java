package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryBillingDraftStores {
    private PrimaryBillingDraftStores() {}

    public static PrimaryBillingDraftStore newMemoryPrimaryBillingDraftStore() {
        return new MemoryPrimaryBillingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryBillingDraftStore newCachedPrimaryBillingDraftStore(PrimaryBillingDraftStore inner, int ttl, Clock clock) {
        return new CachedPrimaryBillingDraftStore(inner, Caches.<PrimaryBillingDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PrimaryBillingDraft> findPrimaryBillingDrafts(PrimaryBillingDraftStore store, PrimaryBillingDraftQuery query) {
        return query.apply(store.list());
    }
}
