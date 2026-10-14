package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendRecordStores {
    private VendorSpendRecordStores() {}

    public static VendorSpendRecordStore newMemoryVendorSpendRecordStore() {
        return new MemoryVendorSpendRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendRecordStore newCachedVendorSpendRecordStore(VendorSpendRecordStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendRecordStore(inner, Caches.<VendorSpendRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendRecord> findVendorSpendRecords(VendorSpendRecordStore store, VendorSpendRecordQuery query) {
        return query.apply(store.list());
    }
}
