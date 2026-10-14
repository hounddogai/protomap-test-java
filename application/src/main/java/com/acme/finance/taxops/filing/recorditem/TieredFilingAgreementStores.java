package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredFilingAgreementStores {
    private TieredFilingAgreementStores() {}

    public static TieredFilingAgreementStore newMemoryTieredFilingAgreementStore() {
        return new MemoryTieredFilingAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredFilingAgreementStore newCachedTieredFilingAgreementStore(TieredFilingAgreementStore inner, int ttl, Clock clock) {
        return new CachedTieredFilingAgreementStore(
                inner,
                Caches.<TieredFilingAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredFilingAgreement> findTieredFilingAgreements(TieredFilingAgreementStore store, TieredFilingAgreementQuery query) {
        return query.apply(store.list());
    }
}
