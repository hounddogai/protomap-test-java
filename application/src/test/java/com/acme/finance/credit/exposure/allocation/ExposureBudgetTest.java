package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureBudgetTest {
    @Test
    void startsInCreated() {
        ExposureBudget item = ExposureBudgets.newExposureBudget("code-847", "name-136");
        assertEquals(ExposureBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ExposureBudget item = ExposureBudgets.newExposureBudget("code-847", "name-136");
        try {
            item.moveTo(ExposureBudgetStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureBudgetStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ExposureBudget item = ExposureBudgets.newExposureBudget("code-847", "name-136");
        item.setStatus(ExposureBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureBudgetStatus.CREATED), "move");
    }
}
