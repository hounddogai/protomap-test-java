package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTaxLotDraftStores {
    private DefaultTaxLotDraftStores() {}

    public static DefaultTaxLotDraftStore newMemoryDefaultTaxLotDraftStore() {
        return new MemoryDefaultTaxLotDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTaxLotDraftStore newCachedDefaultTaxLotDraftStore(DefaultTaxLotDraftStore inner, int ttl, Clock clock) {
        return new CachedDefaultTaxLotDraftStore(inner, Caches.<DefaultTaxLotDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DefaultTaxLotDraft> findDefaultTaxLotDrafts(DefaultTaxLotDraftStore store, DefaultTaxLotDraftQuery query) {
        return query.apply(store.list());
    }
}
