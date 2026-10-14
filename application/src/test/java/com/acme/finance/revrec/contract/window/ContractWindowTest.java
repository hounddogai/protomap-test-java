package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractWindowTest {
    @Test
    void startsInProposed() {
        ContractWindow item = ContractWindows.newContractWindow("code-294", "label-501");
        assertEquals(ContractWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ContractWindow item = ContractWindows.newContractWindow("code-294", "label-501");
        try {
            item.moveTo(ContractWindowStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractWindowStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ContractWindow item = ContractWindows.newContractWindow("code-294", "label-501");
        item.setStatus(ContractWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractWindowStatus.PROPOSED), "move");
    }
}
