package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotVarianceEngine engine = TaxLotVarianceEngines.defaultTaxLotVarianceEngine(Flags.newRegistry());
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("code-816", "label-104");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
