package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingDraftStores {
    private BillingDraftStores() {}

    public static BillingDraftStore newMemoryBillingDraftStore() {
        return new MemoryBillingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingDraftStore newCachedBillingDraftStore(BillingDraftStore inner, int ttl, Clock clock) {
        return new CachedBillingDraftStore(inner, Caches.<BillingDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BillingDraft> findBillingDrafts(BillingDraftStore store, BillingDraftQuery query) {
        return query.apply(store.list());
    }
}
