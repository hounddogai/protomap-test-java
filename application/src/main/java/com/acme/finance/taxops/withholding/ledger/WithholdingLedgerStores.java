package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingLedgerStores {
    private WithholdingLedgerStores() {}

    public static WithholdingLedgerStore newMemoryWithholdingLedgerStore() {
        return new MemoryWithholdingLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingLedgerStore newCachedWithholdingLedgerStore(WithholdingLedgerStore inner, int ttl, Clock clock) {
        return new CachedWithholdingLedgerStore(inner, Caches.<WithholdingLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingLedger> findWithholdingLedgers(WithholdingLedgerStore store, WithholdingLedgerQuery query) {
        return query.apply(store.list());
    }
}
