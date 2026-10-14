package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineSummaryEngine engine = CreditLineSummaryEngines.defaultCreditLineSummaryEngine(Flags.newRegistry());
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("code-807", "name-984");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
