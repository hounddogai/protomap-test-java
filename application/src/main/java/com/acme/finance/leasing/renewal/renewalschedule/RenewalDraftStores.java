package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalDraftStores {
    private RenewalDraftStores() {}

    public static RenewalDraftStore newMemoryRenewalDraftStore() {
        return new MemoryRenewalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalDraftStore newCachedRenewalDraftStore(RenewalDraftStore inner, int ttl, Clock clock) {
        return new CachedRenewalDraftStore(inner, Caches.<RenewalDraft>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalDraft> findRenewalDrafts(RenewalDraftStore store, RenewalDraftQuery query) {
        return query.apply(store.list());
    }
}
