package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionTemplateStore store = CashPositionTemplateStores.newMemoryCashPositionTemplateStore();
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        store.save(item);
        CashPositionTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
