package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualLedgerStores {
    private AccrualLedgerStores() {}

    public static AccrualLedgerStore newMemoryAccrualLedgerStore() {
        return new MemoryAccrualLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualLedgerStore newCachedAccrualLedgerStore(AccrualLedgerStore inner, int ttl, Clock clock) {
        return new CachedAccrualLedgerStore(inner, Caches.<AccrualLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualLedger> findAccrualLedgers(AccrualLedgerStore store, AccrualLedgerQuery query) {
        return query.apply(store.list());
    }
}
