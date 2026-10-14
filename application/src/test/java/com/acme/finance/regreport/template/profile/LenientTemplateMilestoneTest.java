package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTemplateMilestoneTest {
    @Test
    void startsInDraft() {
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("code-916", "title-427");
        assertEquals(LenientTemplateMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("code-916", "title-427");
        try {
            item.moveTo(LenientTemplateMilestoneStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientTemplateMilestoneStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("code-916", "title-427");
        item.setStatus(LenientTemplateMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientTemplateMilestoneStatus.DRAFT), "move");
    }
}
