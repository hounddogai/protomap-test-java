package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptPreferenceStores {
    private ReceiptPreferenceStores() {}

    public static ReceiptPreferenceStore newMemoryReceiptPreferenceStore() {
        return new MemoryReceiptPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptPreferenceStore newCachedReceiptPreferenceStore(ReceiptPreferenceStore inner, int ttl, Clock clock) {
        return new CachedReceiptPreferenceStore(inner, Caches.<ReceiptPreference>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ReceiptPreference> findReceiptPreferences(ReceiptPreferenceStore store, ReceiptPreferenceQuery query) {
        return query.apply(store.list());
    }
}
