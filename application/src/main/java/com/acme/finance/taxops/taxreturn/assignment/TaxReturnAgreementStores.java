package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnAgreementStores {
    private TaxReturnAgreementStores() {}

    public static TaxReturnAgreementStore newMemoryTaxReturnAgreementStore() {
        return new MemoryTaxReturnAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnAgreementStore newCachedTaxReturnAgreementStore(TaxReturnAgreementStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnAgreementStore(inner, Caches.<TaxReturnAgreement>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnAgreement> findTaxReturnAgreements(TaxReturnAgreementStore store, TaxReturnAgreementQuery query) {
        return query.apply(store.list());
    }
}
