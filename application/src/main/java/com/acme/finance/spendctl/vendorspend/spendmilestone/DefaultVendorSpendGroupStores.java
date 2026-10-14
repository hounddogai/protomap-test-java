package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultVendorSpendGroupStores {
    private DefaultVendorSpendGroupStores() {}

    public static DefaultVendorSpendGroupStore newMemoryDefaultVendorSpendGroupStore() {
        return new MemoryDefaultVendorSpendGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultVendorSpendGroupStore newCachedDefaultVendorSpendGroupStore(DefaultVendorSpendGroupStore inner, int ttl, Clock clock) {
        return new CachedDefaultVendorSpendGroupStore(
                inner,
                Caches.<DefaultVendorSpendGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultVendorSpendGroup> findDefaultVendorSpendGroups(DefaultVendorSpendGroupStore store, DefaultVendorSpendGroupQuery query) {
        return query.apply(store.list());
    }
}
