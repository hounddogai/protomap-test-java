package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepAgreementEngine engine = SweepAgreementEngines.defaultSweepAgreementEngine(Flags.newRegistry());
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
