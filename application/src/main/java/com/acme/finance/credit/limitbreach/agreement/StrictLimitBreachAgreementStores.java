package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictLimitBreachAgreementStores {
    private StrictLimitBreachAgreementStores() {}

    public static StrictLimitBreachAgreementStore newMemoryStrictLimitBreachAgreementStore() {
        return new MemoryStrictLimitBreachAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictLimitBreachAgreementStore newCachedStrictLimitBreachAgreementStore(StrictLimitBreachAgreementStore inner, int ttl, Clock clock) {
        return new CachedStrictLimitBreachAgreementStore(
                inner,
                Caches.<StrictLimitBreachAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictLimitBreachAgreement> findStrictLimitBreachAgreements(StrictLimitBreachAgreementStore store, StrictLimitBreachAgreementQuery query) {
        return query.apply(store.list());
    }
}
