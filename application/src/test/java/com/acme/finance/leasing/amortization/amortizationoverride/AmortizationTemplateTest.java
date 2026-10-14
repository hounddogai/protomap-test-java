package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationTemplateTest {
    @Test
    void startsInIdle() {
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        assertEquals(AmortizationTemplateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        try {
            item.moveTo(AmortizationTemplateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationTemplateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        item.setStatus(AmortizationTemplateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationTemplateStatus.IDLE), "move");
    }
}
