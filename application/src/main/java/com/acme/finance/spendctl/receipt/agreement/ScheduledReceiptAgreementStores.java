package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledReceiptAgreementStores {
    private ScheduledReceiptAgreementStores() {}

    public static ScheduledReceiptAgreementStore newMemoryScheduledReceiptAgreementStore() {
        return new MemoryScheduledReceiptAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledReceiptAgreementStore newCachedScheduledReceiptAgreementStore(ScheduledReceiptAgreementStore inner, int ttl, Clock clock) {
        return new CachedScheduledReceiptAgreementStore(
                inner,
                Caches.<ScheduledReceiptAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledReceiptAgreement> findScheduledReceiptAgreements(ScheduledReceiptAgreementStore store, ScheduledReceiptAgreementQuery query) {
        return query.apply(store.list());
    }
}
