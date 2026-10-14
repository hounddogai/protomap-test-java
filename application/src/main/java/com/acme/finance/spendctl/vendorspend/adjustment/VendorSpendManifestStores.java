package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendManifestStores {
    private VendorSpendManifestStores() {}

    public static VendorSpendManifestStore newMemoryVendorSpendManifestStore() {
        return new MemoryVendorSpendManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendManifestStore newCachedVendorSpendManifestStore(VendorSpendManifestStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendManifestStore(
                inner,
                Caches.<VendorSpendManifest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendManifest> findVendorSpendManifests(VendorSpendManifestStore store, VendorSpendManifestQuery query) {
        return query.apply(store.list());
    }
}
