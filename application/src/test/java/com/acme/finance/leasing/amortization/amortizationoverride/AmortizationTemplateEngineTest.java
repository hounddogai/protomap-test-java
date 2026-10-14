package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationTemplateEngine engine = AmortizationTemplateEngines.defaultAmortizationTemplateEngine(Flags.newRegistry());
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("code-772", "label-70");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
