package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualReceiptAgreementStores {
    private ManualReceiptAgreementStores() {}

    public static ManualReceiptAgreementStore newMemoryManualReceiptAgreementStore() {
        return new MemoryManualReceiptAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualReceiptAgreementStore newCachedManualReceiptAgreementStore(ManualReceiptAgreementStore inner, int ttl, Clock clock) {
        return new CachedManualReceiptAgreementStore(
                inner,
                Caches.<ManualReceiptAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualReceiptAgreement> findManualReceiptAgreements(ManualReceiptAgreementStore store, ManualReceiptAgreementQuery query) {
        return query.apply(store.list());
    }
}
