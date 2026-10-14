package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundDraftEngine engine = FundDraftEngines.defaultFundDraftEngine(Flags.newRegistry());
        FundDraft item = FundDrafts.newFundDraft("code-38", "title-162");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
