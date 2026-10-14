package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureAllocationTest {
    @Test
    void startsInDraft() {
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        assertEquals(ExposureAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        try {
            item.moveTo(ExposureAllocationStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureAllocationStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        item.setStatus(ExposureAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureAllocationStatus.DRAFT), "move");
    }
}
