package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationTest {
    @Test
    void startsInCreated() {
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("code-800", "name-763");
        assertEquals(FallbackTemplateAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("code-800", "name-763");
        try {
            item.moveTo(FallbackTemplateAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTemplateAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("code-800", "name-763");
        item.setStatus(FallbackTemplateAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTemplateAllocationStatus.CREATED), "move");
    }
}
