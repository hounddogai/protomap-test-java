package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepAgreementStores {
    private SweepAgreementStores() {}

    public static SweepAgreementStore newMemorySweepAgreementStore() {
        return new MemorySweepAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepAgreementStore newCachedSweepAgreementStore(SweepAgreementStore inner, int ttl, Clock clock) {
        return new CachedSweepAgreementStore(inner, Caches.<SweepAgreement>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SweepAgreement> findSweepAgreements(SweepAgreementStore store, SweepAgreementQuery query) {
        return query.apply(store.list());
    }
}
