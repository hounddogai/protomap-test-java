package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyVendorSpendRecordStores {
    private LegacyVendorSpendRecordStores() {}

    public static LegacyVendorSpendRecordStore newMemoryLegacyVendorSpendRecordStore() {
        return new MemoryLegacyVendorSpendRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyVendorSpendRecordStore newCachedLegacyVendorSpendRecordStore(LegacyVendorSpendRecordStore inner, int ttl, Clock clock) {
        return new CachedLegacyVendorSpendRecordStore(
                inner,
                Caches.<LegacyVendorSpendRecord>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyVendorSpendRecord> findLegacyVendorSpendRecords(LegacyVendorSpendRecordStore store, LegacyVendorSpendRecordQuery query) {
        return query.apply(store.list());
    }
}
