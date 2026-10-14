package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationTemplateStore store = AmortizationTemplateStores.newMemoryAmortizationTemplateStore();
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        store.save(item);
        AmortizationTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
