package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitDraftStores {
    private SpendLimitDraftStores() {}

    public static SpendLimitDraftStore newMemorySpendLimitDraftStore() {
        return new MemorySpendLimitDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitDraftStore newCachedSpendLimitDraftStore(SpendLimitDraftStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitDraftStore(inner, Caches.<SpendLimitDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SpendLimitDraft> findSpendLimitDrafts(SpendLimitDraftStore store, SpendLimitDraftQuery query) {
        return query.apply(store.list());
    }
}
