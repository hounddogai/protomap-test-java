package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentRuleTest {
    @Test
    void startsInIdle() {
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("code-611", "title-83");
        assertEquals(PrimaryCommitmentRuleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("code-611", "title-83");
        try {
            item.moveTo(PrimaryCommitmentRuleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCommitmentRuleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("code-611", "title-83");
        item.setStatus(PrimaryCommitmentRuleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCommitmentRuleStatus.IDLE), "move");
    }
}
