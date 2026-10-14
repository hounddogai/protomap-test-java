package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingLedgerStores {
    private FilingLedgerStores() {}

    public static FilingLedgerStore newMemoryFilingLedgerStore() {
        return new MemoryFilingLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingLedgerStore newCachedFilingLedgerStore(FilingLedgerStore inner, int ttl, Clock clock) {
        return new CachedFilingLedgerStore(inner, Caches.<FilingLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingLedger> findFilingLedgers(FilingLedgerStore store, FilingLedgerQuery query) {
        return query.apply(store.list());
    }
}
