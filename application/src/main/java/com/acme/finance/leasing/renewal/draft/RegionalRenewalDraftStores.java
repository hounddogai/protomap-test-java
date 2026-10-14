package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalRenewalDraftStores {
    private RegionalRenewalDraftStores() {}

    public static RegionalRenewalDraftStore newMemoryRegionalRenewalDraftStore() {
        return new MemoryRegionalRenewalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalRenewalDraftStore newCachedRegionalRenewalDraftStore(RegionalRenewalDraftStore inner, int ttl, Clock clock) {
        return new CachedRegionalRenewalDraftStore(
                inner,
                Caches.<RegionalRenewalDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalRenewalDraft> findRegionalRenewalDrafts(RegionalRenewalDraftStore store, RegionalRenewalDraftQuery query) {
        return query.apply(store.list());
    }
}
