package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendReviewStores {
    private VendorSpendReviewStores() {}

    public static VendorSpendReviewStore newMemoryVendorSpendReviewStore() {
        return new MemoryVendorSpendReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendReviewStore newCachedVendorSpendReviewStore(VendorSpendReviewStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendReviewStore(inner, Caches.<VendorSpendReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendReview> findVendorSpendReviews(VendorSpendReviewStore store, VendorSpendReviewQuery query) {
        return query.apply(store.list());
    }
}
