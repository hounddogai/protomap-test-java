package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSnapshotTest {
    @Test
    void startsInProposed() {
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        assertEquals(TemplateSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        try {
            item.moveTo(TemplateSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        item.setStatus(TemplateSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateSnapshotStatus.PROPOSED), "move");
    }
}
