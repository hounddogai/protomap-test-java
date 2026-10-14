package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingFilingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFilingBaselineEngine engine = RollingFilingBaselineEngines.defaultRollingFilingBaselineEngine(Flags.newRegistry());
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("code-72", "label-834");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
