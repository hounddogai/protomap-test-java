package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPerformanceObligationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPerformanceObligationLedgerStore store = LenientPerformanceObligationLedgerStores.newMemoryLenientPerformanceObligationLedgerStore();
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        store.save(item);
        LenientPerformanceObligationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
