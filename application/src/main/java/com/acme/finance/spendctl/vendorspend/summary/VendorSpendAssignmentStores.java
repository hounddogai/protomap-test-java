package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendAssignmentStores {
    private VendorSpendAssignmentStores() {}

    public static VendorSpendAssignmentStore newMemoryVendorSpendAssignmentStore() {
        return new MemoryVendorSpendAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendAssignmentStore newCachedVendorSpendAssignmentStore(VendorSpendAssignmentStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendAssignmentStore(
                inner,
                Caches.<VendorSpendAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendAssignment> findVendorSpendAssignments(VendorSpendAssignmentStore store, VendorSpendAssignmentQuery query) {
        return query.apply(store.list());
    }
}
