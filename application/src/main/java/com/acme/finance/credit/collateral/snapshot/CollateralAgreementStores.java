package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralAgreementStores {
    private CollateralAgreementStores() {}

    public static CollateralAgreementStore newMemoryCollateralAgreementStore() {
        return new MemoryCollateralAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralAgreementStore newCachedCollateralAgreementStore(CollateralAgreementStore inner, int ttl, Clock clock) {
        return new CachedCollateralAgreementStore(
                inner,
                Caches.<CollateralAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CollateralAgreement> findCollateralAgreements(CollateralAgreementStore store, CollateralAgreementQuery query) {
        return query.apply(store.list());
    }
}
