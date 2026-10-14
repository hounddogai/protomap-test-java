package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnLedgerStores {
    private StatutoryReturnLedgerStores() {}

    public static StatutoryReturnLedgerStore newMemoryStatutoryReturnLedgerStore() {
        return new MemoryStatutoryReturnLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnLedgerStore newCachedStatutoryReturnLedgerStore(StatutoryReturnLedgerStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnLedgerStore(
                inner,
                Caches.<StatutoryReturnLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnLedger> findStatutoryReturnLedgers(StatutoryReturnLedgerStore store, StatutoryReturnLedgerQuery query) {
        return query.apply(store.list());
    }
}
