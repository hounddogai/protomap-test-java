package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingEntryStores {
    private WithholdingEntryStores() {}

    public static WithholdingEntryStore newMemoryWithholdingEntryStore() {
        return new MemoryWithholdingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingEntryStore newCachedWithholdingEntryStore(WithholdingEntryStore inner, int ttl, Clock clock) {
        return new CachedWithholdingEntryStore(inner, Caches.<WithholdingEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WithholdingEntry> findWithholdingEntries(WithholdingEntryStore store, WithholdingEntryQuery query) {
        return query.apply(store.list());
    }
}
