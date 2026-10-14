package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractGroupTest {
    @Test
    void startsInNew() {
        ContractGroup item = ContractGroups.newContractGroup("code-903", "label-599");
        assertEquals(ContractGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ContractGroup item = ContractGroups.newContractGroup("code-903", "label-599");
        try {
            item.moveTo(ContractGroupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractGroupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ContractGroup item = ContractGroups.newContractGroup("code-903", "label-599");
        item.setStatus(ContractGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractGroupStatus.NEW), "move");
    }
}
