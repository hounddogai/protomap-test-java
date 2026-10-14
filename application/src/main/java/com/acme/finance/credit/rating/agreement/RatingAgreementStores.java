package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingAgreementStores {
    private RatingAgreementStores() {}

    public static RatingAgreementStore newMemoryRatingAgreementStore() {
        return new MemoryRatingAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingAgreementStore newCachedRatingAgreementStore(RatingAgreementStore inner, int ttl, Clock clock) {
        return new CachedRatingAgreementStore(inner, Caches.<RatingAgreement>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RatingAgreement> findRatingAgreements(RatingAgreementStore store, RatingAgreementQuery query) {
        return query.apply(store.list());
    }
}
