package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedWithholdingAgreementStores {
    private WeightedWithholdingAgreementStores() {}

    public static WeightedWithholdingAgreementStore newMemoryWeightedWithholdingAgreementStore() {
        return new MemoryWeightedWithholdingAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedWithholdingAgreementStore newCachedWeightedWithholdingAgreementStore(WeightedWithholdingAgreementStore inner, int ttl, Clock clock) {
        return new CachedWeightedWithholdingAgreementStore(
                inner,
                Caches.<WeightedWithholdingAgreement>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedWithholdingAgreement> findWeightedWithholdingAgreements(WeightedWithholdingAgreementStore store, WeightedWithholdingAgreementQuery query) {
        return query.apply(store.list());
    }
}
