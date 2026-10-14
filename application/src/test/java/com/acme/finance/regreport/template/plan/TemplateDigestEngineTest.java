package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateDigestEngine engine = TemplateDigestEngines.defaultTemplateDigestEngine(Flags.newRegistry());
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
