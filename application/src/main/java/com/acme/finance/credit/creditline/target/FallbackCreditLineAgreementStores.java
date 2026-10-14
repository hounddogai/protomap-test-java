package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCreditLineAgreementStores {
    private FallbackCreditLineAgreementStores() {}

    public static FallbackCreditLineAgreementStore newMemoryFallbackCreditLineAgreementStore() {
        return new MemoryFallbackCreditLineAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCreditLineAgreementStore newCachedFallbackCreditLineAgreementStore(FallbackCreditLineAgreementStore inner, int ttl, Clock clock) {
        return new CachedFallbackCreditLineAgreementStore(
                inner,
                Caches.<FallbackCreditLineAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCreditLineAgreement> findFallbackCreditLineAgreements(FallbackCreditLineAgreementStore store, FallbackCreditLineAgreementQuery query) {
        return query.apply(store.list());
    }
}
