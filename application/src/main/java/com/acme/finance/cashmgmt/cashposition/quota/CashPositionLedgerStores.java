package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionLedgerStores {
    private CashPositionLedgerStores() {}

    public static CashPositionLedgerStore newMemoryCashPositionLedgerStore() {
        return new MemoryCashPositionLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionLedgerStore newCachedCashPositionLedgerStore(CashPositionLedgerStore inner, int ttl, Clock clock) {
        return new CachedCashPositionLedgerStore(inner, Caches.<CashPositionLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CashPositionLedger> findCashPositionLedgers(CashPositionLedgerStore store, CashPositionLedgerQuery query) {
        return query.apply(store.list());
    }
}
