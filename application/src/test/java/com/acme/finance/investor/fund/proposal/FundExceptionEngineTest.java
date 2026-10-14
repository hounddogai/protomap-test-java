package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundExceptionEngine engine = FundExceptionEngines.defaultFundExceptionEngine(Flags.newRegistry());
        FundException item = FundExceptions.newFundException("code-800", "label-48");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
