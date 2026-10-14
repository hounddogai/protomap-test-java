package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationTargetTest {
    @Test
    void startsInCreated() {
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("code-489", "name-57");
        assertEquals(FallbackValidationTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("code-489", "name-57");
        try {
            item.moveTo(FallbackValidationTargetStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackValidationTargetStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("code-489", "name-57");
        item.setStatus(FallbackValidationTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackValidationTargetStatus.CREATED), "move");
    }
}
