package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralLedgerStores {
    private CollateralLedgerStores() {}

    public static CollateralLedgerStore newMemoryCollateralLedgerStore() {
        return new MemoryCollateralLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralLedgerStore newCachedCollateralLedgerStore(CollateralLedgerStore inner, int ttl, Clock clock) {
        return new CachedCollateralLedgerStore(inner, Caches.<CollateralLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralLedger> findCollateralLedgers(CollateralLedgerStore store, CollateralLedgerQuery query) {
        return query.apply(store.list());
    }
}
