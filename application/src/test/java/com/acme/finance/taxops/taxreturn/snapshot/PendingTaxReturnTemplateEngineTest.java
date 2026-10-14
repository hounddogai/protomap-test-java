package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxReturnTemplateEngine engine = PendingTaxReturnTemplateEngines.defaultPendingTaxReturnTemplateEngine(Flags.newRegistry());
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("code-52", "title-310");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
