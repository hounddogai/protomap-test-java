package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedBankStatementDraftStores {
    private CappedBankStatementDraftStores() {}

    public static CappedBankStatementDraftStore newMemoryCappedBankStatementDraftStore() {
        return new MemoryCappedBankStatementDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedBankStatementDraftStore newCachedCappedBankStatementDraftStore(CappedBankStatementDraftStore inner, int ttl, Clock clock) {
        return new CachedCappedBankStatementDraftStore(
                inner,
                Caches.<CappedBankStatementDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedBankStatementDraft> findCappedBankStatementDrafts(CappedBankStatementDraftStore store, CappedBankStatementDraftQuery query) {
        return query.apply(store.list());
    }
}
