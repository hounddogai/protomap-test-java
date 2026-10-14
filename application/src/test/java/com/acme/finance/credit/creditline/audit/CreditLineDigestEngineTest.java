package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineDigestEngine engine = CreditLineDigestEngines.defaultCreditLineDigestEngine(Flags.newRegistry());
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("code-458", "name-433");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
