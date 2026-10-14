package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryTaxLotThresholdEngine engine = PrimaryTaxLotThresholdEngines.defaultPrimaryTaxLotThresholdEngine(Flags.newRegistry());
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("code-882", "title-7");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
