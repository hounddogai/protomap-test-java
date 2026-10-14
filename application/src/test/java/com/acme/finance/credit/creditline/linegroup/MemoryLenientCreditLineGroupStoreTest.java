package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCreditLineGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCreditLineGroupStore store = LenientCreditLineGroupStores.newMemoryLenientCreditLineGroupStore();
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("code-221", "name-625");
        store.save(item);
        LenientCreditLineGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
