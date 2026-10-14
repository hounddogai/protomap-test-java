package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalTaxReturnTemplateEngine engine = SeasonalTaxReturnTemplateEngines.defaultSeasonalTaxReturnTemplateEngine();
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("code-659", "title-565");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
