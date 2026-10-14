package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseAgreementStores {
    private RightOfUseAgreementStores() {}

    public static RightOfUseAgreementStore newMemoryRightOfUseAgreementStore() {
        return new MemoryRightOfUseAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseAgreementStore newCachedRightOfUseAgreementStore(RightOfUseAgreementStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseAgreementStore(
                inner,
                Caches.<RightOfUseAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUseAgreement> findRightOfUseAgreements(RightOfUseAgreementStore store, RightOfUseAgreementQuery query) {
        return query.apply(store.list());
    }
}
