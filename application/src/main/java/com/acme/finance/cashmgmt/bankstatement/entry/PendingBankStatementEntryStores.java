package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingBankStatementEntryStores {
    private PendingBankStatementEntryStores() {}

    public static PendingBankStatementEntryStore newMemoryPendingBankStatementEntryStore() {
        return new MemoryPendingBankStatementEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingBankStatementEntryStore newCachedPendingBankStatementEntryStore(PendingBankStatementEntryStore inner, int ttl, Clock clock) {
        return new CachedPendingBankStatementEntryStore(
                inner,
                Caches.<PendingBankStatementEntry>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingBankStatementEntry> findPendingBankStatementEntries(PendingBankStatementEntryStore store, PendingBankStatementEntryQuery query) {
        return query.apply(store.list());
    }
}
