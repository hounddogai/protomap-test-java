package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCreditLineBundleTest {
    @Test
    void startsInDraft() {
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("code-460", "label-120");
        assertEquals(RollingCreditLineBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("code-460", "label-120");
        try {
            item.moveTo(RollingCreditLineBundleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCreditLineBundleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("code-460", "label-120");
        item.setStatus(RollingCreditLineBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCreditLineBundleStatus.DRAFT), "move");
    }
}
