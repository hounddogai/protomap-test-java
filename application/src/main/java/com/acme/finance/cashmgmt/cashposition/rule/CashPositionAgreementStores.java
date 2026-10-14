package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionAgreementStores {
    private CashPositionAgreementStores() {}

    public static CashPositionAgreementStore newMemoryCashPositionAgreementStore() {
        return new MemoryCashPositionAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionAgreementStore newCachedCashPositionAgreementStore(CashPositionAgreementStore inner, int ttl, Clock clock) {
        return new CachedCashPositionAgreementStore(
                inner,
                Caches.<CashPositionAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionAgreement> findCashPositionAgreements(CashPositionAgreementStore store, CashPositionAgreementQuery query) {
        return query.apply(store.list());
    }
}
