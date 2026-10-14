package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingDraftStores {
    private WithholdingDraftStores() {}

    public static WithholdingDraftStore newMemoryWithholdingDraftStore() {
        return new MemoryWithholdingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingDraftStore newCachedWithholdingDraftStore(WithholdingDraftStore inner, int ttl, Clock clock) {
        return new CachedWithholdingDraftStore(inner, Caches.<WithholdingDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingDraft> findWithholdingDrafts(WithholdingDraftStore store, WithholdingDraftQuery query) {
        return query.apply(store.list());
    }
}
