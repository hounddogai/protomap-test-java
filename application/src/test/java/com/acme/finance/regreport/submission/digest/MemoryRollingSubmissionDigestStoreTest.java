package com.acme.finance.regreport.submission.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingSubmissionDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingSubmissionDigestStore store = RollingSubmissionDigestStores.newMemoryRollingSubmissionDigestStore();
        RollingSubmissionDigest item = RollingSubmissionDigests.newRollingSubmissionDigest("code-207", "name-523");
        store.save(item);
        RollingSubmissionDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
