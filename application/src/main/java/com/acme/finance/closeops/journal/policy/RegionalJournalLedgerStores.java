package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalJournalLedgerStores {
    private RegionalJournalLedgerStores() {}

    public static RegionalJournalLedgerStore newMemoryRegionalJournalLedgerStore() {
        return new MemoryRegionalJournalLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalJournalLedgerStore newCachedRegionalJournalLedgerStore(RegionalJournalLedgerStore inner, int ttl, Clock clock) {
        return new CachedRegionalJournalLedgerStore(
                inner,
                Caches.<RegionalJournalLedger>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalJournalLedger> findRegionalJournalLedgers(RegionalJournalLedgerStore store, RegionalJournalLedgerQuery query) {
        return query.apply(store.list());
    }
}
