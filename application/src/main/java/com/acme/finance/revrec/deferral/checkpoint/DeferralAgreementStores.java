package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralAgreementStores {
    private DeferralAgreementStores() {}

    public static DeferralAgreementStore newMemoryDeferralAgreementStore() {
        return new MemoryDeferralAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralAgreementStore newCachedDeferralAgreementStore(DeferralAgreementStore inner, int ttl, Clock clock) {
        return new CachedDeferralAgreementStore(inner, Caches.<DeferralAgreement>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralAgreement> findDeferralAgreements(DeferralAgreementStore store, DeferralAgreementQuery query) {
        return query.apply(store.list());
    }
}
