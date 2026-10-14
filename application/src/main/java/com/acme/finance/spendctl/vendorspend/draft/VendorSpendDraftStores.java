package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendDraftStores {
    private VendorSpendDraftStores() {}

    public static VendorSpendDraftStore newMemoryVendorSpendDraftStore() {
        return new MemoryVendorSpendDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendDraftStore newCachedVendorSpendDraftStore(VendorSpendDraftStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendDraftStore(inner, Caches.<VendorSpendDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VendorSpendDraft> findVendorSpendDrafts(VendorSpendDraftStore store, VendorSpendDraftQuery query) {
        return query.apply(store.list());
    }
}
