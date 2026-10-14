package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAssignmentTest {
    @Test
    void startsInOpen() {
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        assertEquals(TemplateAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        try {
            item.moveTo(TemplateAssignmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateAssignmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        item.setStatus(TemplateAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateAssignmentStatus.OPEN), "move");
    }
}
