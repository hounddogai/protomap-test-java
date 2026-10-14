package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundRequestEngine engine = FundRequestEngines.defaultFundRequestEngine(Flags.newRegistry());
        FundRequest item = FundRequests.newFundRequest("code-26", "title-143");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
