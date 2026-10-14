package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBudgetTest {
    @Test
    void startsInOpen() {
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        assertEquals(ScenarioBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        try {
            item.moveTo(ScenarioBudgetStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioBudgetStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        item.setStatus(ScenarioBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioBudgetStatus.OPEN), "move");
    }
}
