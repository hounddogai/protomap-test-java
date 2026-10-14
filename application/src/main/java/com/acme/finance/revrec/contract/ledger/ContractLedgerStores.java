package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractLedgerStores {
    private ContractLedgerStores() {}

    public static ContractLedgerStore newMemoryContractLedgerStore() {
        return new MemoryContractLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractLedgerStore newCachedContractLedgerStore(ContractLedgerStore inner, int ttl, Clock clock) {
        return new CachedContractLedgerStore(inner, Caches.<ContractLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ContractLedger> findContractLedgers(ContractLedgerStore store, ContractLedgerQuery query) {
        return query.apply(store.list());
    }
}
