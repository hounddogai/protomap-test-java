package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTaxReturnGroupTest {
    @Test
    void startsInIdle() {
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("code-986", "label-453");
        assertEquals(RollingTaxReturnGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("code-986", "label-453");
        try {
            item.moveTo(RollingTaxReturnGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingTaxReturnGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("code-986", "label-453");
        item.setStatus(RollingTaxReturnGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingTaxReturnGroupStatus.IDLE), "move");
    }
}
