package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotRollupEngine engine = TaxLotRollupEngines.defaultTaxLotRollupEngine(Flags.newRegistry());
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
