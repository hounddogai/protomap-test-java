package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureAssignmentStore store = ExposureAssignmentStores.newMemoryExposureAssignmentStore();
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        store.save(item);
        ExposureAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
