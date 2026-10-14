package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictSubmissionExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictSubmissionExceptionStore store = StrictSubmissionExceptionStores.newMemoryStrictSubmissionExceptionStore();
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("code-544", "label-44");
        store.save(item);
        StrictSubmissionException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
