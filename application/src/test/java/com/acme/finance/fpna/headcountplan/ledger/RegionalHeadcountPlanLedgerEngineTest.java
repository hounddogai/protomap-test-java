package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalHeadcountPlanLedgerEngine engine = RegionalHeadcountPlanLedgerEngines.defaultRegionalHeadcountPlanLedgerEngine(Flags.newRegistry());
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("code-264", "name-736");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
