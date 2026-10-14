package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAllocationTest {
    @Test
    void startsInDraft() {
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        assertEquals(TemplateAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        try {
            item.moveTo(TemplateAllocationStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateAllocationStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        item.setStatus(TemplateAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateAllocationStatus.DRAFT), "move");
    }
}
