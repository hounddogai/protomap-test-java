package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotDigestEngine engine = TaxLotDigestEngines.defaultTaxLotDigestEngine(Flags.newRegistry());
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
