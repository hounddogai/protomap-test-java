package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitAgreementStores {
    private SpendLimitAgreementStores() {}

    public static SpendLimitAgreementStore newMemorySpendLimitAgreementStore() {
        return new MemorySpendLimitAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitAgreementStore newCachedSpendLimitAgreementStore(SpendLimitAgreementStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitAgreementStore(inner, Caches.<SpendLimitAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitAgreement> findSpendLimitAgreements(SpendLimitAgreementStore store, SpendLimitAgreementQuery query) {
        return query.apply(store.list());
    }
}
