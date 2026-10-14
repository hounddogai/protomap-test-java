package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachNoticeStore store = PolicyBreachNoticeStores.newMemoryPolicyBreachNoticeStore();
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        store.save(item);
        PolicyBreachNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
