package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDriverAgreementStores {
    private CappedDriverAgreementStores() {}

    public static CappedDriverAgreementStore newMemoryCappedDriverAgreementStore() {
        return new MemoryCappedDriverAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDriverAgreementStore newCachedCappedDriverAgreementStore(CappedDriverAgreementStore inner, int ttl, Clock clock) {
        return new CachedCappedDriverAgreementStore(
                inner,
                Caches.<CappedDriverAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedDriverAgreement> findCappedDriverAgreements(CappedDriverAgreementStore store, CappedDriverAgreementQuery query) {
        return query.apply(store.list());
    }
}
