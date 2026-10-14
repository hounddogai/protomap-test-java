package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedValidationTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedValidationTemplateEngine engine = WeightedValidationTemplateEngines.defaultWeightedValidationTemplateEngine(Flags.newRegistry());
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
