package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualBankStatementDraftStores {
    private ManualBankStatementDraftStores() {}

    public static ManualBankStatementDraftStore newMemoryManualBankStatementDraftStore() {
        return new MemoryManualBankStatementDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualBankStatementDraftStore newCachedManualBankStatementDraftStore(ManualBankStatementDraftStore inner, int ttl, Clock clock) {
        return new CachedManualBankStatementDraftStore(
                inner,
                Caches.<ManualBankStatementDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualBankStatementDraft> findManualBankStatementDrafts(ManualBankStatementDraftStore store, ManualBankStatementDraftQuery query) {
        return query.apply(store.list());
    }
}
