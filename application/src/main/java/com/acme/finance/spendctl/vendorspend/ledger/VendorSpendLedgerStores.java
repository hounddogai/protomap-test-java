package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendLedgerStores {
    private VendorSpendLedgerStores() {}

    public static VendorSpendLedgerStore newMemoryVendorSpendLedgerStore() {
        return new MemoryVendorSpendLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendLedgerStore newCachedVendorSpendLedgerStore(VendorSpendLedgerStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendLedgerStore(inner, Caches.<VendorSpendLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VendorSpendLedger> findVendorSpendLedgers(VendorSpendLedgerStore store, VendorSpendLedgerQuery query) {
        return query.apply(store.list());
    }
}
