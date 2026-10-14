package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionQuotaStore store = SubmissionQuotaStores.newMemorySubmissionQuotaStore();
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("code-155", "label-423");
        store.save(item);
        SubmissionQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
