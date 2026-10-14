package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanAgreementStores {
    private HeadcountPlanAgreementStores() {}

    public static HeadcountPlanAgreementStore newMemoryHeadcountPlanAgreementStore() {
        return new MemoryHeadcountPlanAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanAgreementStore newCachedHeadcountPlanAgreementStore(HeadcountPlanAgreementStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanAgreementStore(
                inner,
                Caches.<HeadcountPlanAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanAgreement> findHeadcountPlanAgreements(HeadcountPlanAgreementStore store, HeadcountPlanAgreementQuery query) {
        return query.apply(store.list());
    }
}
