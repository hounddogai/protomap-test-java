package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDriverLedgerStores {
    private StrictDriverLedgerStores() {}

    public static StrictDriverLedgerStore newMemoryStrictDriverLedgerStore() {
        return new MemoryStrictDriverLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDriverLedgerStore newCachedStrictDriverLedgerStore(StrictDriverLedgerStore inner, int ttl, Clock clock) {
        return new CachedStrictDriverLedgerStore(inner, Caches.<StrictDriverLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<StrictDriverLedger> findStrictDriverLedgers(StrictDriverLedgerStore store, StrictDriverLedgerQuery query) {
        return query.apply(store.list());
    }
}
