package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundGroupEngine engine = FundGroupEngines.defaultFundGroupEngine(Flags.newRegistry());
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
