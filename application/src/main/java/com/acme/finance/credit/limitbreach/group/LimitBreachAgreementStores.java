package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachAgreementStores {
    private LimitBreachAgreementStores() {}

    public static LimitBreachAgreementStore newMemoryLimitBreachAgreementStore() {
        return new MemoryLimitBreachAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachAgreementStore newCachedLimitBreachAgreementStore(LimitBreachAgreementStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachAgreementStore(
                inner,
                Caches.<LimitBreachAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachAgreement> findLimitBreachAgreements(LimitBreachAgreementStore store, LimitBreachAgreementQuery query) {
        return query.apply(store.list());
    }
}
