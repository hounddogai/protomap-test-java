package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientTaxReturnDraftStores {
    private LenientTaxReturnDraftStores() {}

    public static LenientTaxReturnDraftStore newMemoryLenientTaxReturnDraftStore() {
        return new MemoryLenientTaxReturnDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientTaxReturnDraftStore newCachedLenientTaxReturnDraftStore(LenientTaxReturnDraftStore inner, int ttl, Clock clock) {
        return new CachedLenientTaxReturnDraftStore(
                inner,
                Caches.<LenientTaxReturnDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientTaxReturnDraft> findLenientTaxReturnDrafts(LenientTaxReturnDraftStore store, LenientTaxReturnDraftQuery query) {
        return query.apply(store.list());
    }
}
