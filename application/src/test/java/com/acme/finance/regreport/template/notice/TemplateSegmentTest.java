package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSegmentTest {
    @Test
    void startsInProposed() {
        TemplateSegment item = TemplateSegments.newTemplateSegment("code-607", "name-693");
        assertEquals(TemplateSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TemplateSegment item = TemplateSegments.newTemplateSegment("code-607", "name-693");
        try {
            item.moveTo(TemplateSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TemplateSegment item = TemplateSegments.newTemplateSegment("code-607", "name-693");
        item.setStatus(TemplateSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateSegmentStatus.PROPOSED), "move");
    }
}
