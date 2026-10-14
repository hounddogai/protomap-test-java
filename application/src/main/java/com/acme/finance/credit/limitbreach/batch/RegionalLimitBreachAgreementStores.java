package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalLimitBreachAgreementStores {
    private RegionalLimitBreachAgreementStores() {}

    public static RegionalLimitBreachAgreementStore newMemoryRegionalLimitBreachAgreementStore() {
        return new MemoryRegionalLimitBreachAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalLimitBreachAgreementStore newCachedRegionalLimitBreachAgreementStore(RegionalLimitBreachAgreementStore inner, int ttl, Clock clock) {
        return new CachedRegionalLimitBreachAgreementStore(
                inner,
                Caches.<RegionalLimitBreachAgreement>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalLimitBreachAgreement> findRegionalLimitBreachAgreements(RegionalLimitBreachAgreementStore store, RegionalLimitBreachAgreementQuery query) {
        return query.apply(store.list());
    }
}
