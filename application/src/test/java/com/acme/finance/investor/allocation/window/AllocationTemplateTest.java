package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationTemplateTest {
    @Test
    void startsInCreated() {
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("code-528", "title-274");
        assertEquals(AllocationTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("code-528", "title-274");
        try {
            item.moveTo(AllocationTemplateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationTemplateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("code-528", "title-274");
        item.setStatus(AllocationTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationTemplateStatus.CREATED), "move");
    }
}
