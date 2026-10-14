package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCollateralLedgerStores {
    private GlobalCollateralLedgerStores() {}

    public static GlobalCollateralLedgerStore newMemoryGlobalCollateralLedgerStore() {
        return new MemoryGlobalCollateralLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCollateralLedgerStore newCachedGlobalCollateralLedgerStore(GlobalCollateralLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalCollateralLedgerStore(
                inner,
                Caches.<GlobalCollateralLedger>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCollateralLedger> findGlobalCollateralLedgers(GlobalCollateralLedgerStore store, GlobalCollateralLedgerQuery query) {
        return query.apply(store.list());
    }
}
