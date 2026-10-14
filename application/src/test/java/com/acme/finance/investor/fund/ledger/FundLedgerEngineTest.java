package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundLedgerEngine engine = FundLedgerEngines.defaultFundLedgerEngine(Flags.newRegistry());
        FundLedger item = FundLedgers.newFundLedger("code-185", "name-44");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
