package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnDraftStores {
    private TaxReturnDraftStores() {}

    public static TaxReturnDraftStore newMemoryTaxReturnDraftStore() {
        return new MemoryTaxReturnDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnDraftStore newCachedTaxReturnDraftStore(TaxReturnDraftStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnDraftStore(inner, Caches.<TaxReturnDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnDraft> findTaxReturnDrafts(TaxReturnDraftStore store, TaxReturnDraftQuery query) {
        return query.apply(store.list());
    }
}
