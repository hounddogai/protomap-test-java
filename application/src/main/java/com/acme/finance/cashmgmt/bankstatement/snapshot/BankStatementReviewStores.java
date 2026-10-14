package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementReviewStores {
    private BankStatementReviewStores() {}

    public static BankStatementReviewStore newMemoryBankStatementReviewStore() {
        return new MemoryBankStatementReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementReviewStore newCachedBankStatementReviewStore(BankStatementReviewStore inner, int ttl, Clock clock) {
        return new CachedBankStatementReviewStore(inner, Caches.<BankStatementReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BankStatementReview> findBankStatementReviews(BankStatementReviewStore store, BankStatementReviewQuery query) {
        return query.apply(store.list());
    }
}
