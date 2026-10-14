package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictStatutoryReturnDraftStores {
    private StrictStatutoryReturnDraftStores() {}

    public static StrictStatutoryReturnDraftStore newMemoryStrictStatutoryReturnDraftStore() {
        return new MemoryStrictStatutoryReturnDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictStatutoryReturnDraftStore newCachedStrictStatutoryReturnDraftStore(StrictStatutoryReturnDraftStore inner, int ttl, Clock clock) {
        return new CachedStrictStatutoryReturnDraftStore(
                inner,
                Caches.<StrictStatutoryReturnDraft>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictStatutoryReturnDraft> findStrictStatutoryReturnDrafts(StrictStatutoryReturnDraftStore store, StrictStatutoryReturnDraftQuery query) {
        return query.apply(store.list());
    }
}
