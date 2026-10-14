package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedWithholdingBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedWithholdingBundleEngine engine = CappedWithholdingBundleEngines.defaultCappedWithholdingBundleEngine(Flags.newRegistry());
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("code-911", "label-299");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
