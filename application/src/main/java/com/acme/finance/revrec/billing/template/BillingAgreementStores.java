package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingAgreementStores {
    private BillingAgreementStores() {}

    public static BillingAgreementStore newMemoryBillingAgreementStore() {
        return new MemoryBillingAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingAgreementStore newCachedBillingAgreementStore(BillingAgreementStore inner, int ttl, Clock clock) {
        return new CachedBillingAgreementStore(inner, Caches.<BillingAgreement>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingAgreement> findBillingAgreements(BillingAgreementStore store, BillingAgreementQuery query) {
        return query.apply(store.list());
    }
}
