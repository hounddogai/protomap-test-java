package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardTemplateTest {
    @Test
    void startsInNew() {
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("code-695", "label-105");
        assertEquals(ManualPurchaseCardTemplateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("code-695", "label-105");
        try {
            item.moveTo(ManualPurchaseCardTemplateStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPurchaseCardTemplateStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("code-695", "label-105");
        item.setStatus(ManualPurchaseCardTemplateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPurchaseCardTemplateStatus.NEW), "move");
    }
}
