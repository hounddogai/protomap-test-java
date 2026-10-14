package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLimitBreachAgreementStores {
    private ManualLimitBreachAgreementStores() {}

    public static ManualLimitBreachAgreementStore newMemoryManualLimitBreachAgreementStore() {
        return new MemoryManualLimitBreachAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLimitBreachAgreementStore newCachedManualLimitBreachAgreementStore(ManualLimitBreachAgreementStore inner, int ttl, Clock clock) {
        return new CachedManualLimitBreachAgreementStore(
                inner,
                Caches.<ManualLimitBreachAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualLimitBreachAgreement> findManualLimitBreachAgreements(ManualLimitBreachAgreementStore store, ManualLimitBreachAgreementQuery query) {
        return query.apply(store.list());
    }
}
