package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCashPositionDraftStores {
    private GlobalCashPositionDraftStores() {}

    public static GlobalCashPositionDraftStore newMemoryGlobalCashPositionDraftStore() {
        return new MemoryGlobalCashPositionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCashPositionDraftStore newCachedGlobalCashPositionDraftStore(GlobalCashPositionDraftStore inner, int ttl, Clock clock) {
        return new CachedGlobalCashPositionDraftStore(
                inner,
                Caches.<GlobalCashPositionDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCashPositionDraft> findGlobalCashPositionDrafts(GlobalCashPositionDraftStore store, GlobalCashPositionDraftQuery query) {
        return query.apply(store.list());
    }
}
