package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractNoticeStores {
    private ContractNoticeStores() {}

    public static ContractNoticeStore newMemoryContractNoticeStore() {
        return new MemoryContractNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractNoticeStore newCachedContractNoticeStore(ContractNoticeStore inner, int ttl, Clock clock) {
        return new CachedContractNoticeStore(inner, Caches.<ContractNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractNotice> findContractNotices(ContractNoticeStore store, ContractNoticeQuery query) {
        return query.apply(store.list());
    }
}
