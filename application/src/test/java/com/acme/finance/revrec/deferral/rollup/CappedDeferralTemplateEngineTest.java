package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedDeferralTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedDeferralTemplateEngine engine = CappedDeferralTemplateEngines.defaultCappedDeferralTemplateEngine(Flags.newRegistry());
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
