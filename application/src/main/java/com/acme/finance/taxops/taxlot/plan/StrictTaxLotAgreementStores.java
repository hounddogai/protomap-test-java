package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxLotAgreementStores {
    private StrictTaxLotAgreementStores() {}

    public static StrictTaxLotAgreementStore newMemoryStrictTaxLotAgreementStore() {
        return new MemoryStrictTaxLotAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxLotAgreementStore newCachedStrictTaxLotAgreementStore(StrictTaxLotAgreementStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxLotAgreementStore(
                inner,
                Caches.<StrictTaxLotAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictTaxLotAgreement> findStrictTaxLotAgreements(StrictTaxLotAgreementStore store, StrictTaxLotAgreementQuery query) {
        return query.apply(store.list());
    }
}
