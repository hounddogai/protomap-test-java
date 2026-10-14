package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPerformanceObligationAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPerformanceObligationAgreementStore store = GlobalPerformanceObligationAgreementStores.newMemoryGlobalPerformanceObligationAgreementStore();
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("code-519", "label-257");
        store.save(item);
        GlobalPerformanceObligationAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
