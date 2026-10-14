package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientAmortizationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientAmortizationSummaryStore store = LenientAmortizationSummaryStores.newMemoryLenientAmortizationSummaryStore();
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        store.save(item);
        LenientAmortizationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
