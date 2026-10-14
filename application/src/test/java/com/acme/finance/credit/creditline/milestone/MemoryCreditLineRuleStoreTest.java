package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineRuleStore store = CreditLineRuleStores.newMemoryCreditLineRuleStore();
        CreditLineRule item = CreditLineRules.newCreditLineRule("code-43", "name-399");
        store.save(item);
        CreditLineRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
