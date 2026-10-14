package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCollateralAgreementStores {
    private RegionalCollateralAgreementStores() {}

    public static RegionalCollateralAgreementStore newMemoryRegionalCollateralAgreementStore() {
        return new MemoryRegionalCollateralAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCollateralAgreementStore newCachedRegionalCollateralAgreementStore(RegionalCollateralAgreementStore inner, int ttl, Clock clock) {
        return new CachedRegionalCollateralAgreementStore(
                inner,
                Caches.<RegionalCollateralAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCollateralAgreement> findRegionalCollateralAgreements(RegionalCollateralAgreementStore store, RegionalCollateralAgreementQuery query) {
        return query.apply(store.list());
    }
}
