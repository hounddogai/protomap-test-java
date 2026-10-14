package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementVarianceEngine engine = BankStatementVarianceEngines.defaultBankStatementVarianceEngine(Flags.newRegistry());
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
