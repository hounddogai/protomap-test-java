package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundAgreementStores {
    private FundAgreementStores() {}

    public static FundAgreementStore newMemoryFundAgreementStore() {
        return new MemoryFundAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundAgreementStore newCachedFundAgreementStore(FundAgreementStore inner, int ttl, Clock clock) {
        return new CachedFundAgreementStore(inner, Caches.<FundAgreement>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundAgreement> findFundAgreements(FundAgreementStore store, FundAgreementQuery query) {
        return query.apply(store.list());
    }
}
