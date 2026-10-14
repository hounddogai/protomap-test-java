package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTaxReturnAgreementStores {
    private DefaultTaxReturnAgreementStores() {}

    public static DefaultTaxReturnAgreementStore newMemoryDefaultTaxReturnAgreementStore() {
        return new MemoryDefaultTaxReturnAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTaxReturnAgreementStore newCachedDefaultTaxReturnAgreementStore(DefaultTaxReturnAgreementStore inner, int ttl, Clock clock) {
        return new CachedDefaultTaxReturnAgreementStore(
                inner,
                Caches.<DefaultTaxReturnAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultTaxReturnAgreement> findDefaultTaxReturnAgreements(DefaultTaxReturnAgreementStore store, DefaultTaxReturnAgreementQuery query) {
        return query.apply(store.list());
    }
}
