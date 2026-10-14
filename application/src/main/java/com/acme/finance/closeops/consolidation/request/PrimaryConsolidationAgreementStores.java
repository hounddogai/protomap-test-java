package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryConsolidationAgreementStores {
    private PrimaryConsolidationAgreementStores() {}

    public static PrimaryConsolidationAgreementStore newMemoryPrimaryConsolidationAgreementStore() {
        return new MemoryPrimaryConsolidationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryConsolidationAgreementStore newCachedPrimaryConsolidationAgreementStore(PrimaryConsolidationAgreementStore inner, int ttl, Clock clock) {
        return new CachedPrimaryConsolidationAgreementStore(
                inner,
                Caches.<PrimaryConsolidationAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryConsolidationAgreement> findPrimaryConsolidationAgreements(PrimaryConsolidationAgreementStore store, PrimaryConsolidationAgreementQuery query) {
        return query.apply(store.list());
    }
}
