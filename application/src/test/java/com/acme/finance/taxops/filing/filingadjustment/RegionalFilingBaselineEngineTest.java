package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalFilingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalFilingBaselineEngine engine = RegionalFilingBaselineEngines.defaultRegionalFilingBaselineEngine(Flags.newRegistry());
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("code-838", "name-910");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
