package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionAgreementStore store = SubmissionAgreementStores.newMemorySubmissionAgreementStore();
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("code-934", "title-419");
        store.save(item);
        SubmissionAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
