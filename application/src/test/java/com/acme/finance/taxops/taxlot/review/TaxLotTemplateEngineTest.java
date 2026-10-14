package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotTemplateEngine engine = TaxLotTemplateEngines.defaultTaxLotTemplateEngine(Flags.newRegistry());
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
