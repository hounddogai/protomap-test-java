package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractReviewStores {
    private ContractReviewStores() {}

    public static ContractReviewStore newMemoryContractReviewStore() {
        return new MemoryContractReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractReviewStore newCachedContractReviewStore(ContractReviewStore inner, int ttl, Clock clock) {
        return new CachedContractReviewStore(inner, Caches.<ContractReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractReview> findContractReviews(ContractReviewStore store, ContractReviewQuery query) {
        return query.apply(store.list());
    }
}
