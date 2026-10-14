package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTemplateTest {
    @Test
    void startsInCreated() {
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("code-319", "title-645");
        assertEquals(ScheduleTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("code-319", "title-645");
        try {
            item.moveTo(ScheduleTemplateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleTemplateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("code-319", "title-645");
        item.setStatus(ScheduleTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleTemplateStatus.CREATED), "move");
    }
}
