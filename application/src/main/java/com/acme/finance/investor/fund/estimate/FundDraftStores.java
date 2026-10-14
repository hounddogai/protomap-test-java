package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundDraftStores {
    private FundDraftStores() {}

    public static FundDraftStore newMemoryFundDraftStore() {
        return new MemoryFundDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundDraftStore newCachedFundDraftStore(FundDraftStore inner, int ttl, Clock clock) {
        return new CachedFundDraftStore(inner, Caches.<FundDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundDraft> findFundDrafts(FundDraftStore store, FundDraftQuery query) {
        return query.apply(store.list());
    }
}
