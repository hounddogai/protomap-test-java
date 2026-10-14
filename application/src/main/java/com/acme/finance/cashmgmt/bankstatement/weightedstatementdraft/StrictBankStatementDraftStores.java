package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictBankStatementDraftStores {
    private StrictBankStatementDraftStores() {}

    public static StrictBankStatementDraftStore newMemoryStrictBankStatementDraftStore() {
        return new MemoryStrictBankStatementDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictBankStatementDraftStore newCachedStrictBankStatementDraftStore(StrictBankStatementDraftStore inner, int ttl, Clock clock) {
        return new CachedStrictBankStatementDraftStore(
                inner,
                Caches.<StrictBankStatementDraft>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictBankStatementDraft> findStrictBankStatementDrafts(StrictBankStatementDraftStore store, StrictBankStatementDraftQuery query) {
        return query.apply(store.list());
    }
}
