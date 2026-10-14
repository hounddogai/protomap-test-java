package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCapitalCallLedgerStores {
    private RegionalCapitalCallLedgerStores() {}

    public static RegionalCapitalCallLedgerStore newMemoryRegionalCapitalCallLedgerStore() {
        return new MemoryRegionalCapitalCallLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCapitalCallLedgerStore newCachedRegionalCapitalCallLedgerStore(RegionalCapitalCallLedgerStore inner, int ttl, Clock clock) {
        return new CachedRegionalCapitalCallLedgerStore(
                inner,
                Caches.<RegionalCapitalCallLedger>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCapitalCallLedger> findRegionalCapitalCallLedgers(RegionalCapitalCallLedgerStore store, RegionalCapitalCallLedgerQuery query) {
        return query.apply(store.list());
    }
}
