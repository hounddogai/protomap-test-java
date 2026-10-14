package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRenewalAgreementStores {
    private WeightedRenewalAgreementStores() {}

    public static WeightedRenewalAgreementStore newMemoryWeightedRenewalAgreementStore() {
        return new MemoryWeightedRenewalAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRenewalAgreementStore newCachedWeightedRenewalAgreementStore(WeightedRenewalAgreementStore inner, int ttl, Clock clock) {
        return new CachedWeightedRenewalAgreementStore(
                inner,
                Caches.<WeightedRenewalAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRenewalAgreement> findWeightedRenewalAgreements(WeightedRenewalAgreementStore store, WeightedRenewalAgreementQuery query) {
        return query.apply(store.list());
    }
}
