package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotAgreementStores {
    private TaxLotAgreementStores() {}

    public static TaxLotAgreementStore newMemoryTaxLotAgreementStore() {
        return new MemoryTaxLotAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotAgreementStore newCachedTaxLotAgreementStore(TaxLotAgreementStore inner, int ttl, Clock clock) {
        return new CachedTaxLotAgreementStore(inner, Caches.<TaxLotAgreement>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotAgreement> findTaxLotAgreements(TaxLotAgreementStore store, TaxLotAgreementQuery query) {
        return query.apply(store.list());
    }
}
