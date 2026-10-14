package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationOverrideTest {
    @Test
    void startsInRequested() {
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        assertEquals(AmortizationOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        try {
            item.moveTo(AmortizationOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        item.setStatus(AmortizationOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationOverrideStatus.REQUESTED), "move");
    }
}
