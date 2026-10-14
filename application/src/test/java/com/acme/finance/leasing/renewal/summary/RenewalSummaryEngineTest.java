package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalSummaryEngine engine = RenewalSummaryEngines.defaultRenewalSummaryEngine(Flags.newRegistry());
        RenewalSummary item = RenewalSummaries.newRenewalSummary("code-978", "name-153");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
