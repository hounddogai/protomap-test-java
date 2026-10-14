package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractAgreementStores {
    private ContractAgreementStores() {}

    public static ContractAgreementStore newMemoryContractAgreementStore() {
        return new MemoryContractAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractAgreementStore newCachedContractAgreementStore(ContractAgreementStore inner, int ttl, Clock clock) {
        return new CachedContractAgreementStore(inner, Caches.<ContractAgreement>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractAgreement> findContractAgreements(ContractAgreementStore store, ContractAgreementQuery query) {
        return query.apply(store.list());
    }
}
