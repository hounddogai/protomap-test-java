package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreTest {
    @Test
    void startsInOpen() {
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        assertEquals(PolicyBreachScoreStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        try {
            item.moveTo(PolicyBreachScoreStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachScoreStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        item.setStatus(PolicyBreachScoreStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachScoreStatus.OPEN), "move");
    }
}
