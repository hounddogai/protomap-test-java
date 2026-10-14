package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractRecordStores {
    private ContractRecordStores() {}

    public static ContractRecordStore newMemoryContractRecordStore() {
        return new MemoryContractRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractRecordStore newCachedContractRecordStore(ContractRecordStore inner, int ttl, Clock clock) {
        return new CachedContractRecordStore(inner, Caches.<ContractRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractRecord> findContractRecords(ContractRecordStore store, ContractRecordQuery query) {
        return query.apply(store.list());
    }
}
