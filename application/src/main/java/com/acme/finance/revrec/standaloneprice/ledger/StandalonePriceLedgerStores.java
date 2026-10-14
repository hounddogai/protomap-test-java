package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceLedgerStores {
    private StandalonePriceLedgerStores() {}

    public static StandalonePriceLedgerStore newMemoryStandalonePriceLedgerStore() {
        return new MemoryStandalonePriceLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceLedgerStore newCachedStandalonePriceLedgerStore(StandalonePriceLedgerStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceLedgerStore(
                inner,
                Caches.<StandalonePriceLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceLedger> findStandalonePriceLedgers(StandalonePriceLedgerStore store, StandalonePriceLedgerQuery query) {
        return query.apply(store.list());
    }
}
