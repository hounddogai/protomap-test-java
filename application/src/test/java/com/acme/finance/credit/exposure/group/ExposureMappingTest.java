package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureMappingTest {
    @Test
    void startsInCreated() {
        ExposureMapping item = ExposureMappings.newExposureMapping("code-460", "title-51");
        assertEquals(ExposureMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ExposureMapping item = ExposureMappings.newExposureMapping("code-460", "title-51");
        try {
            item.moveTo(ExposureMappingStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureMappingStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ExposureMapping item = ExposureMappings.newExposureMapping("code-460", "title-51");
        item.setStatus(ExposureMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureMappingStatus.CREATED), "move");
    }
}
