package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalTaxReturnLedgerStores {
    private GlobalTaxReturnLedgerStores() {}

    public static GlobalTaxReturnLedgerStore newMemoryGlobalTaxReturnLedgerStore() {
        return new MemoryGlobalTaxReturnLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalTaxReturnLedgerStore newCachedGlobalTaxReturnLedgerStore(GlobalTaxReturnLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalTaxReturnLedgerStore(
                inner,
                Caches.<GlobalTaxReturnLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalTaxReturnLedger> findGlobalTaxReturnLedgers(GlobalTaxReturnLedgerStore store, GlobalTaxReturnLedgerQuery query) {
        return query.apply(store.list());
    }
}
