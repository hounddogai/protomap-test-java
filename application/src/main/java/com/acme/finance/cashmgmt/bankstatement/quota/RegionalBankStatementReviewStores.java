package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBankStatementReviewStores {
    private RegionalBankStatementReviewStores() {}

    public static RegionalBankStatementReviewStore newMemoryRegionalBankStatementReviewStore() {
        return new MemoryRegionalBankStatementReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBankStatementReviewStore newCachedRegionalBankStatementReviewStore(RegionalBankStatementReviewStore inner, int ttl, Clock clock) {
        return new CachedRegionalBankStatementReviewStore(
                inner,
                Caches.<RegionalBankStatementReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBankStatementReview> findRegionalBankStatementReviews(RegionalBankStatementReviewStore store, RegionalBankStatementReviewQuery query) {
        return query.apply(store.list());
    }
}
