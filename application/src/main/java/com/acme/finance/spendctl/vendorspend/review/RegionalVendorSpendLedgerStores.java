package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalVendorSpendLedgerStores {
    private RegionalVendorSpendLedgerStores() {}

    public static RegionalVendorSpendLedgerStore newMemoryRegionalVendorSpendLedgerStore() {
        return new MemoryRegionalVendorSpendLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalVendorSpendLedgerStore newCachedRegionalVendorSpendLedgerStore(RegionalVendorSpendLedgerStore inner, int ttl, Clock clock) {
        return new CachedRegionalVendorSpendLedgerStore(
                inner,
                Caches.<RegionalVendorSpendLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalVendorSpendLedger> findRegionalVendorSpendLedgers(RegionalVendorSpendLedgerStore store, RegionalVendorSpendLedgerQuery query) {
        return query.apply(store.list());
    }
}
