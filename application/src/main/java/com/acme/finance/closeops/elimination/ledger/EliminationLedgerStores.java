package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationLedgerStores {
    private EliminationLedgerStores() {}

    public static EliminationLedgerStore newMemoryEliminationLedgerStore() {
        return new MemoryEliminationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationLedgerStore newCachedEliminationLedgerStore(EliminationLedgerStore inner, int ttl, Clock clock) {
        return new CachedEliminationLedgerStore(inner, Caches.<EliminationLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<EliminationLedger> findEliminationLedgers(EliminationLedgerStore store, EliminationLedgerQuery query) {
        return query.apply(store.list());
    }
}
