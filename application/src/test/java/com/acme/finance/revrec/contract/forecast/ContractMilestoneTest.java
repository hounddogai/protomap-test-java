package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractMilestoneTest {
    @Test
    void startsInPlanned() {
        ContractMilestone item = ContractMilestones.newContractMilestone("code-233", "name-933");
        assertEquals(ContractMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ContractMilestone item = ContractMilestones.newContractMilestone("code-233", "name-933");
        try {
            item.moveTo(ContractMilestoneStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractMilestoneStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ContractMilestone item = ContractMilestones.newContractMilestone("code-233", "name-933");
        item.setStatus(ContractMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractMilestoneStatus.PLANNED), "move");
    }
}
