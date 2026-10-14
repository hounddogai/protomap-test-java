package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverMappingTest {
    @Test
    void startsInOpen() {
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        assertEquals(DriverMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        try {
            item.moveTo(DriverMappingStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverMappingStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        item.setStatus(DriverMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverMappingStatus.OPEN), "move");
    }
}
