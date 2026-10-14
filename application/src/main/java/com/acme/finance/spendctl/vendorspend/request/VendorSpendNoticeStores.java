package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendNoticeStores {
    private VendorSpendNoticeStores() {}

    public static VendorSpendNoticeStore newMemoryVendorSpendNoticeStore() {
        return new MemoryVendorSpendNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendNoticeStore newCachedVendorSpendNoticeStore(VendorSpendNoticeStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendNoticeStore(inner, Caches.<VendorSpendNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VendorSpendNotice> findVendorSpendNotices(VendorSpendNoticeStore store, VendorSpendNoticeQuery query) {
        return query.apply(store.list());
    }
}
