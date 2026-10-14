package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientVendorSpendBaselineStores {
    private LenientVendorSpendBaselineStores() {}

    public static LenientVendorSpendBaselineStore newMemoryLenientVendorSpendBaselineStore() {
        return new MemoryLenientVendorSpendBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientVendorSpendBaselineStore newCachedLenientVendorSpendBaselineStore(LenientVendorSpendBaselineStore inner, int ttl, Clock clock) {
        return new CachedLenientVendorSpendBaselineStore(
                inner,
                Caches.<LenientVendorSpendBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientVendorSpendBaseline> findLenientVendorSpendBaselines(LenientVendorSpendBaselineStore store, LenientVendorSpendBaselineQuery query) {
        return query.apply(store.list());
    }
}
