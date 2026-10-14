package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBankStatementEntryStores {
    private RegionalBankStatementEntryStores() {}

    public static RegionalBankStatementEntryStore newMemoryRegionalBankStatementEntryStore() {
        return new MemoryRegionalBankStatementEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBankStatementEntryStore newCachedRegionalBankStatementEntryStore(RegionalBankStatementEntryStore inner, int ttl, Clock clock) {
        return new CachedRegionalBankStatementEntryStore(
                inner,
                Caches.<RegionalBankStatementEntry>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBankStatementEntry> findRegionalBankStatementEntries(RegionalBankStatementEntryStore store, RegionalBankStatementEntryQuery query) {
        return query.apply(store.list());
    }
}
