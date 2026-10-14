package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureGroupTest {
    @Test
    void startsInOpen() {
        ExposureGroup item = ExposureGroups.newExposureGroup("code-590", "label-623");
        assertEquals(ExposureGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ExposureGroup item = ExposureGroups.newExposureGroup("code-590", "label-623");
        try {
            item.moveTo(ExposureGroupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureGroupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ExposureGroup item = ExposureGroups.newExposureGroup("code-590", "label-623");
        item.setStatus(ExposureGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureGroupStatus.OPEN), "move");
    }
}
