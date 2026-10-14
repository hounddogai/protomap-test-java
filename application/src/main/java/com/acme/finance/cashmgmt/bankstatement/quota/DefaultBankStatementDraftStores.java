package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultBankStatementDraftStores {
    private DefaultBankStatementDraftStores() {}

    public static DefaultBankStatementDraftStore newMemoryDefaultBankStatementDraftStore() {
        return new MemoryDefaultBankStatementDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultBankStatementDraftStore newCachedDefaultBankStatementDraftStore(DefaultBankStatementDraftStore inner, int ttl, Clock clock) {
        return new CachedDefaultBankStatementDraftStore(
                inner,
                Caches.<DefaultBankStatementDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultBankStatementDraft> findDefaultBankStatementDrafts(DefaultBankStatementDraftStore store, DefaultBankStatementDraftQuery query) {
        return query.apply(store.list());
    }
}
