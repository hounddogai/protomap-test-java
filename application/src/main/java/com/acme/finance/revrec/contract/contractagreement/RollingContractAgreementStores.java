package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingContractAgreementStores {
    private RollingContractAgreementStores() {}

    public static RollingContractAgreementStore newMemoryRollingContractAgreementStore() {
        return new MemoryRollingContractAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingContractAgreementStore newCachedRollingContractAgreementStore(RollingContractAgreementStore inner, int ttl, Clock clock) {
        return new CachedRollingContractAgreementStore(
                inner,
                Caches.<RollingContractAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingContractAgreement> findRollingContractAgreements(RollingContractAgreementStore store, RollingContractAgreementQuery query) {
        return query.apply(store.list());
    }
}
