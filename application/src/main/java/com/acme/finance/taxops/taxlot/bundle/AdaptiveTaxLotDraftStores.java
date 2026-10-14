package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveTaxLotDraftStores {
    private AdaptiveTaxLotDraftStores() {}

    public static AdaptiveTaxLotDraftStore newMemoryAdaptiveTaxLotDraftStore() {
        return new MemoryAdaptiveTaxLotDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveTaxLotDraftStore newCachedAdaptiveTaxLotDraftStore(AdaptiveTaxLotDraftStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveTaxLotDraftStore(
                inner,
                Caches.<AdaptiveTaxLotDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveTaxLotDraft> findAdaptiveTaxLotDrafts(AdaptiveTaxLotDraftStore store, AdaptiveTaxLotDraftQuery query) {
        return query.apply(store.list());
    }
}
