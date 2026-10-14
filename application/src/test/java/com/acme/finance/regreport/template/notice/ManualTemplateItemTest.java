package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualTemplateItemTest {
    @Test
    void startsInRequested() {
        ManualTemplateItem item = ManualTemplateItems.newManualTemplateItem("code-619", "label-241");
        assertEquals(ManualTemplateItemStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ManualTemplateItem item = ManualTemplateItems.newManualTemplateItem("code-619", "label-241");
        try {
            item.moveTo(ManualTemplateItemStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualTemplateItemStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualTemplateItem item = ManualTemplateItems.newManualTemplateItem("code-619", "label-241");
        item.setStatus(ManualTemplateItemStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualTemplateItemStatus.REQUESTED), "move");
    }
}
