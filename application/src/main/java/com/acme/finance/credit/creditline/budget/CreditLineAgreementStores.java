package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineAgreementStores {
    private CreditLineAgreementStores() {}

    public static CreditLineAgreementStore newMemoryCreditLineAgreementStore() {
        return new MemoryCreditLineAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineAgreementStore newCachedCreditLineAgreementStore(CreditLineAgreementStore inner, int ttl, Clock clock) {
        return new CachedCreditLineAgreementStore(
                inner,
                Caches.<CreditLineAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineAgreement> findCreditLineAgreements(CreditLineAgreementStore store, CreditLineAgreementQuery query) {
        return query.apply(store.list());
    }
}
