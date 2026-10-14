package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendProfileStores {
    private VendorSpendProfileStores() {}

    public static VendorSpendProfileStore newMemoryVendorSpendProfileStore() {
        return new MemoryVendorSpendProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendProfileStore newCachedVendorSpendProfileStore(VendorSpendProfileStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendProfileStore(inner, Caches.<VendorSpendProfile>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VendorSpendProfile> findVendorSpendProfiles(VendorSpendProfileStore store, VendorSpendProfileQuery query) {
        return query.apply(store.list());
    }
}
