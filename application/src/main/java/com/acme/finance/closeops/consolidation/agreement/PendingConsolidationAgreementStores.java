package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingConsolidationAgreementStores {
    private PendingConsolidationAgreementStores() {}

    public static PendingConsolidationAgreementStore newMemoryPendingConsolidationAgreementStore() {
        return new MemoryPendingConsolidationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingConsolidationAgreementStore newCachedPendingConsolidationAgreementStore(PendingConsolidationAgreementStore inner, int ttl, Clock clock) {
        return new CachedPendingConsolidationAgreementStore(
                inner,
                Caches.<PendingConsolidationAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingConsolidationAgreement> findPendingConsolidationAgreements(PendingConsolidationAgreementStore store, PendingConsolidationAgreementQuery query) {
        return query.apply(store.list());
    }
}
