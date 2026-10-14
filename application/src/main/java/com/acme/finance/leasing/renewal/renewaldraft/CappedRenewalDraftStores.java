package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRenewalDraftStores {
    private CappedRenewalDraftStores() {}

    public static CappedRenewalDraftStore newMemoryCappedRenewalDraftStore() {
        return new MemoryCappedRenewalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRenewalDraftStore newCachedCappedRenewalDraftStore(CappedRenewalDraftStore inner, int ttl, Clock clock) {
        return new CachedCappedRenewalDraftStore(inner, Caches.<CappedRenewalDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CappedRenewalDraft> findCappedRenewalDrafts(CappedRenewalDraftStore store, CappedRenewalDraftQuery query) {
        return query.apply(store.list());
    }
}
