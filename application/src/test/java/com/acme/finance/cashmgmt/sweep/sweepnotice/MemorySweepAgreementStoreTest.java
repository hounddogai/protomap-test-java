package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepAgreementStore store = SweepAgreementStores.newMemorySweepAgreementStore();
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        store.save(item);
        SweepAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
