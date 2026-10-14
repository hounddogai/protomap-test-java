package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordTest {
    @Test
    void startsInIdle() {
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        assertEquals(PolicyBreachRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        try {
            item.moveTo(PolicyBreachRecordStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachRecordStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        item.setStatus(PolicyBreachRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachRecordStatus.IDLE), "move");
    }
}
