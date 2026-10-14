package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxLotDraftStores {
    private PendingTaxLotDraftStores() {}

    public static PendingTaxLotDraftStore newMemoryPendingTaxLotDraftStore() {
        return new MemoryPendingTaxLotDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxLotDraftStore newCachedPendingTaxLotDraftStore(PendingTaxLotDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxLotDraftStore(inner, Caches.<PendingTaxLotDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PendingTaxLotDraft> findPendingTaxLotDrafts(PendingTaxLotDraftStore store, PendingTaxLotDraftQuery query) {
        return query.apply(store.list());
    }
}
