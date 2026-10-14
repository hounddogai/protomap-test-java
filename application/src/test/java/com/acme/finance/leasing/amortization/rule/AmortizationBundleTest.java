package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBundleTest {
    @Test
    void startsInProposed() {
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("code-650", "name-445");
        assertEquals(AmortizationBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("code-650", "name-445");
        try {
            item.moveTo(AmortizationBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("code-650", "name-445");
        item.setStatus(AmortizationBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationBundleStatus.PROPOSED), "move");
    }
}
