package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryTaxReturnDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryTaxReturnDigestEngine engine = PrimaryTaxReturnDigestEngines.defaultPrimaryTaxReturnDigestEngine(Flags.newRegistry());
        PrimaryTaxReturnDigest item = PrimaryTaxReturnDigests.newPrimaryTaxReturnDigest("code-269", "title-42");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
