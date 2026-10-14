package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationAgreementStores {
    private EliminationAgreementStores() {}

    public static EliminationAgreementStore newMemoryEliminationAgreementStore() {
        return new MemoryEliminationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationAgreementStore newCachedEliminationAgreementStore(EliminationAgreementStore inner, int ttl, Clock clock) {
        return new CachedEliminationAgreementStore(
                inner,
                Caches.<EliminationAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<EliminationAgreement> findEliminationAgreements(EliminationAgreementStore store, EliminationAgreementQuery query) {
        return query.apply(store.list());
    }
}
