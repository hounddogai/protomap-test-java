package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCapitalCallAgreementStores {
    private ManualCapitalCallAgreementStores() {}

    public static ManualCapitalCallAgreementStore newMemoryManualCapitalCallAgreementStore() {
        return new MemoryManualCapitalCallAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCapitalCallAgreementStore newCachedManualCapitalCallAgreementStore(ManualCapitalCallAgreementStore inner, int ttl, Clock clock) {
        return new CachedManualCapitalCallAgreementStore(
                inner,
                Caches.<ManualCapitalCallAgreement>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualCapitalCallAgreement> findManualCapitalCallAgreements(ManualCapitalCallAgreementStore store, ManualCapitalCallAgreementQuery query) {
        return query.apply(store.list());
    }
}
