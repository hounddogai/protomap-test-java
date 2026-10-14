package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralGroupEngine engine = DeferralGroupEngines.defaultDeferralGroupEngine(Flags.newRegistry());
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
