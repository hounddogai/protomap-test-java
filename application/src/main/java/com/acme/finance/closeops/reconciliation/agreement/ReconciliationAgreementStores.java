package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationAgreementStores {
    private ReconciliationAgreementStores() {}

    public static ReconciliationAgreementStore newMemoryReconciliationAgreementStore() {
        return new MemoryReconciliationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationAgreementStore newCachedReconciliationAgreementStore(ReconciliationAgreementStore inner, int ttl, Clock clock) {
        return new CachedReconciliationAgreementStore(
                inner,
                Caches.<ReconciliationAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationAgreement> findReconciliationAgreements(ReconciliationAgreementStore store, ReconciliationAgreementQuery query) {
        return query.apply(store.list());
    }
}
