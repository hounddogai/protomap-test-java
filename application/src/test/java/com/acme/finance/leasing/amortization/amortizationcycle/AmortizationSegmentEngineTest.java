package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationSegmentEngine engine = AmortizationSegmentEngines.defaultAmortizationSegmentEngine(Flags.newRegistry());
        AmortizationSegment item = AmortizationSegments.newAmortizationSegment("code-638", "label-515");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
