package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionDraftStores {
    private CashPositionDraftStores() {}

    public static CashPositionDraftStore newMemoryCashPositionDraftStore() {
        return new MemoryCashPositionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionDraftStore newCachedCashPositionDraftStore(CashPositionDraftStore inner, int ttl, Clock clock) {
        return new CachedCashPositionDraftStore(inner, Caches.<CashPositionDraft>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CashPositionDraft> findCashPositionDrafts(CashPositionDraftStore store, CashPositionDraftQuery query) {
        return query.apply(store.list());
    }
}
