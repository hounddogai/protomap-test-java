package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalStatutoryReturnLedgerStores {
    private SeasonalStatutoryReturnLedgerStores() {}

    public static SeasonalStatutoryReturnLedgerStore newMemorySeasonalStatutoryReturnLedgerStore() {
        return new MemorySeasonalStatutoryReturnLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalStatutoryReturnLedgerStore newCachedSeasonalStatutoryReturnLedgerStore(SeasonalStatutoryReturnLedgerStore inner, int ttl, Clock clock) {
        return new CachedSeasonalStatutoryReturnLedgerStore(
                inner,
                Caches.<SeasonalStatutoryReturnLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalStatutoryReturnLedger> findSeasonalStatutoryReturnLedgers(SeasonalStatutoryReturnLedgerStore store, SeasonalStatutoryReturnLedgerQuery query) {
        return query.apply(store.list());
    }
}
