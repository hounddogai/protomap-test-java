package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineLedgerStores {
    private CreditLineLedgerStores() {}

    public static CreditLineLedgerStore newMemoryCreditLineLedgerStore() {
        return new MemoryCreditLineLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineLedgerStore newCachedCreditLineLedgerStore(CreditLineLedgerStore inner, int ttl, Clock clock) {
        return new CachedCreditLineLedgerStore(inner, Caches.<CreditLineLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CreditLineLedger> findCreditLineLedgers(CreditLineLedgerStore store, CreditLineLedgerQuery query) {
        return query.apply(store.list());
    }
}
