package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceAgreementStores {
    private VarianceAgreementStores() {}

    public static VarianceAgreementStore newMemoryVarianceAgreementStore() {
        return new MemoryVarianceAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceAgreementStore newCachedVarianceAgreementStore(VarianceAgreementStore inner, int ttl, Clock clock) {
        return new CachedVarianceAgreementStore(inner, Caches.<VarianceAgreement>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VarianceAgreement> findVarianceAgreements(VarianceAgreementStore store, VarianceAgreementQuery query) {
        return query.apply(store.list());
    }
}
