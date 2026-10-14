package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptAgreementStores {
    private ReceiptAgreementStores() {}

    public static ReceiptAgreementStore newMemoryReceiptAgreementStore() {
        return new MemoryReceiptAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptAgreementStore newCachedReceiptAgreementStore(ReceiptAgreementStore inner, int ttl, Clock clock) {
        return new CachedReceiptAgreementStore(inner, Caches.<ReceiptAgreement>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ReceiptAgreement> findReceiptAgreements(ReceiptAgreementStore store, ReceiptAgreementQuery query) {
        return query.apply(store.list());
    }
}
