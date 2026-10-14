package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveStatutoryReturnDraftStores {
    private AdaptiveStatutoryReturnDraftStores() {}

    public static AdaptiveStatutoryReturnDraftStore newMemoryAdaptiveStatutoryReturnDraftStore() {
        return new MemoryAdaptiveStatutoryReturnDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveStatutoryReturnDraftStore newCachedAdaptiveStatutoryReturnDraftStore(AdaptiveStatutoryReturnDraftStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveStatutoryReturnDraftStore(
                inner,
                Caches.<AdaptiveStatutoryReturnDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveStatutoryReturnDraft> findAdaptiveStatutoryReturnDrafts(AdaptiveStatutoryReturnDraftStore store, AdaptiveStatutoryReturnDraftQuery query) {
        return query.apply(store.list());
    }
}
