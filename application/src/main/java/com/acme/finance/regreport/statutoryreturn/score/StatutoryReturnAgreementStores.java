package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnAgreementStores {
    private StatutoryReturnAgreementStores() {}

    public static StatutoryReturnAgreementStore newMemoryStatutoryReturnAgreementStore() {
        return new MemoryStatutoryReturnAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnAgreementStore newCachedStatutoryReturnAgreementStore(StatutoryReturnAgreementStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnAgreementStore(
                inner,
                Caches.<StatutoryReturnAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnAgreement> findStatutoryReturnAgreements(StatutoryReturnAgreementStore store, StatutoryReturnAgreementQuery query) {
        return query.apply(store.list());
    }
}
