package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnLedgerStores {
    private TaxReturnLedgerStores() {}

    public static TaxReturnLedgerStore newMemoryTaxReturnLedgerStore() {
        return new MemoryTaxReturnLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnLedgerStore newCachedTaxReturnLedgerStore(TaxReturnLedgerStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnLedgerStore(inner, Caches.<TaxReturnLedger>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnLedger> findTaxReturnLedgers(TaxReturnLedgerStore store, TaxReturnLedgerQuery query) {
        return query.apply(store.list());
    }
}
