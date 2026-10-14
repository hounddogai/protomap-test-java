package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverLedgerStores {
    private DriverLedgerStores() {}

    public static DriverLedgerStore newMemoryDriverLedgerStore() {
        return new MemoryDriverLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverLedgerStore newCachedDriverLedgerStore(DriverLedgerStore inner, int ttl, Clock clock) {
        return new CachedDriverLedgerStore(inner, Caches.<DriverLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverLedger> findDriverLedgers(DriverLedgerStore store, DriverLedgerQuery query) {
        return query.apply(store.list());
    }
}
