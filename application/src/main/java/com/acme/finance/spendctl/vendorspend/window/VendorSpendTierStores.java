package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendTierStores {
    private VendorSpendTierStores() {}

    public static VendorSpendTierStore newMemoryVendorSpendTierStore() {
        return new MemoryVendorSpendTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendTierStore newCachedVendorSpendTierStore(VendorSpendTierStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendTierStore(inner, Caches.<VendorSpendTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VendorSpendTier> findVendorSpendTiers(VendorSpendTierStore store, VendorSpendTierQuery query) {
        return query.apply(store.list());
    }
}
