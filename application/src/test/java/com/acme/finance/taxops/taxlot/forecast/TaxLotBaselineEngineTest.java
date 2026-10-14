package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotBaselineEngine engine = TaxLotBaselineEngines.defaultTaxLotBaselineEngine(Flags.newRegistry());
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("code-556", "title-383");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
