package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateItemTest {
    @Test
    void startsInCreated() {
        TemplateItem item = TemplateItems.newTemplateItem("code-765", "label-362");
        assertEquals(TemplateItemStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        TemplateItem item = TemplateItems.newTemplateItem("code-765", "label-362");
        try {
            item.moveTo(TemplateItemStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateItemStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplateItem item = TemplateItems.newTemplateItem("code-765", "label-362");
        item.setStatus(TemplateItemStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateItemStatus.CREATED), "move");
    }
}
