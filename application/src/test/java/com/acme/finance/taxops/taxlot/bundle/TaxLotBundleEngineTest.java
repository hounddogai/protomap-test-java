package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotBundleEngine engine = TaxLotBundleEngines.defaultTaxLotBundleEngine(Flags.newRegistry());
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
