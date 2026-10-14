package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureNoticeStore store = ExposureNoticeStores.newMemoryExposureNoticeStore();
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        store.save(item);
        ExposureNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
