package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReconciliationAgreementStores {
    private DefaultReconciliationAgreementStores() {}

    public static DefaultReconciliationAgreementStore newMemoryDefaultReconciliationAgreementStore() {
        return new MemoryDefaultReconciliationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReconciliationAgreementStore newCachedDefaultReconciliationAgreementStore(DefaultReconciliationAgreementStore inner, int ttl, Clock clock) {
        return new CachedDefaultReconciliationAgreementStore(
                inner,
                Caches.<DefaultReconciliationAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultReconciliationAgreement> findDefaultReconciliationAgreements(DefaultReconciliationAgreementStore store, DefaultReconciliationAgreementQuery query) {
        return query.apply(store.list());
    }
}
