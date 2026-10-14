package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVendorSpendRollupStores {
    private PrimaryVendorSpendRollupStores() {}

    public static PrimaryVendorSpendRollupStore newMemoryPrimaryVendorSpendRollupStore() {
        return new MemoryPrimaryVendorSpendRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVendorSpendRollupStore newCachedPrimaryVendorSpendRollupStore(PrimaryVendorSpendRollupStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVendorSpendRollupStore(
                inner,
                Caches.<PrimaryVendorSpendRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVendorSpendRollup> findPrimaryVendorSpendRollups(PrimaryVendorSpendRollupStore store, PrimaryVendorSpendRollupQuery query) {
        return query.apply(store.list());
    }
}
