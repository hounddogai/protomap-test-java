package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalTaxReturnAdjustmentEngine engine = RegionalTaxReturnAdjustmentEngines.defaultRegionalTaxReturnAdjustmentEngine(Flags.newRegistry());
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
