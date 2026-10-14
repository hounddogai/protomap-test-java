package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultExposureBudgetTest {
    @Test
    void startsInCreated() {
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("code-587", "name-696");
        assertEquals(DefaultExposureBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("code-587", "name-696");
        try {
            item.moveTo(DefaultExposureBudgetStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultExposureBudgetStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("code-587", "name-696");
        item.setStatus(DefaultExposureBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultExposureBudgetStatus.CREATED), "move");
    }
}
