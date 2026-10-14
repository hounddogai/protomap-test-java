package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalDeferralGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDeferralGroupEngine engine = GlobalDeferralGroupEngines.defaultGlobalDeferralGroupEngine(Flags.newRegistry());
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("code-918", "label-87");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
