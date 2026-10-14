package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientAmortizationSummaryEngine engine = LenientAmortizationSummaryEngines.defaultLenientAmortizationSummaryEngine(Flags.newRegistry());
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
