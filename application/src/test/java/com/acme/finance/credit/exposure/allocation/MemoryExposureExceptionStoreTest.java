package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureExceptionStore store = ExposureExceptionStores.newMemoryExposureExceptionStore();
        ExposureException item = ExposureExceptions.newExposureException("code-938", "title-576");
        store.save(item);
        ExposureException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
