package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRuleTest {
    @Test
    void startsInIdle() {
        DriverRule item = DriverRules.newDriverRule("code-358", "name-418");
        assertEquals(DriverRuleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DriverRule item = DriverRules.newDriverRule("code-358", "name-418");
        try {
            item.moveTo(DriverRuleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverRuleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverRule item = DriverRules.newDriverRule("code-358", "name-418");
        item.setStatus(DriverRuleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverRuleStatus.IDLE), "move");
    }
}
