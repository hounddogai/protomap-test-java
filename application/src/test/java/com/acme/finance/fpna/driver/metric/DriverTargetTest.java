package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverTargetTest {
    @Test
    void startsInCreated() {
        DriverTarget item = DriverTargets.newDriverTarget("code-618", "name-375");
        assertEquals(DriverTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DriverTarget item = DriverTargets.newDriverTarget("code-618", "name-375");
        try {
            item.moveTo(DriverTargetStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverTargetStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DriverTarget item = DriverTargets.newDriverTarget("code-618", "name-375");
        item.setStatus(DriverTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverTargetStatus.CREATED), "move");
    }
}
