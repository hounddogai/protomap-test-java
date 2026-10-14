package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationExceptionStore store = AmortizationExceptionStores.newMemoryAmortizationExceptionStore();
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        store.save(item);
        AmortizationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
