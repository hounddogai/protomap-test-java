package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalLedgerStores {
    private JournalLedgerStores() {}

    public static JournalLedgerStore newMemoryJournalLedgerStore() {
        return new MemoryJournalLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalLedgerStore newCachedJournalLedgerStore(JournalLedgerStore inner, int ttl, Clock clock) {
        return new CachedJournalLedgerStore(inner, Caches.<JournalLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<JournalLedger> findJournalLedgers(JournalLedgerStore store, JournalLedgerQuery query) {
        return query.apply(store.list());
    }
}
