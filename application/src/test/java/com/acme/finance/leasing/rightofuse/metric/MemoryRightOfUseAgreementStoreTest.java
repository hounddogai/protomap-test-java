package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseAgreementStore store = RightOfUseAgreementStores.newMemoryRightOfUseAgreementStore();
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        store.save(item);
        RightOfUseAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
