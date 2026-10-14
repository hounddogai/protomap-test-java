package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationSegmentTest {
    @Test
    void startsInCreated() {
        AmortizationSegment item = AmortizationSegments.newAmortizationSegment("code-638", "label-515");
        assertEquals(AmortizationSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AmortizationSegment item = AmortizationSegments.newAmortizationSegment("code-638", "label-515");
        try {
            item.moveTo(AmortizationSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AmortizationSegment item = AmortizationSegments.newAmortizationSegment("code-638", "label-515");
        item.setStatus(AmortizationSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationSegmentStatus.CREATED), "move");
    }
}
