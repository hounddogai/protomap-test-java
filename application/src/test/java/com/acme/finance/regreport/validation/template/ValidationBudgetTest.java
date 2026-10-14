package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBudgetTest {
    @Test
    void startsInNew() {
        ValidationBudget item = ValidationBudgets.newValidationBudget("code-146", "label-345");
        assertEquals(ValidationBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ValidationBudget item = ValidationBudgets.newValidationBudget("code-146", "label-345");
        try {
            item.moveTo(ValidationBudgetStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationBudgetStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ValidationBudget item = ValidationBudgets.newValidationBudget("code-146", "label-345");
        item.setStatus(ValidationBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationBudgetStatus.NEW), "move");
    }
}
