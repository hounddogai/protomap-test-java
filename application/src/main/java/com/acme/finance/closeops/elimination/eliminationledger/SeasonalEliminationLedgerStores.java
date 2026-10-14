package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalEliminationLedgerStores {
    private SeasonalEliminationLedgerStores() {}

    public static SeasonalEliminationLedgerStore newMemorySeasonalEliminationLedgerStore() {
        return new MemorySeasonalEliminationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalEliminationLedgerStore newCachedSeasonalEliminationLedgerStore(SeasonalEliminationLedgerStore inner, int ttl, Clock clock) {
        return new CachedSeasonalEliminationLedgerStore(
                inner,
                Caches.<SeasonalEliminationLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalEliminationLedger> findSeasonalEliminationLedgers(SeasonalEliminationLedgerStore store, SeasonalEliminationLedgerQuery query) {
        return query.apply(store.list());
    }
}
