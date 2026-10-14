package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingBankStatementEstimateEngine engine = PendingBankStatementEstimateEngines.defaultPendingBankStatementEstimateEngine(Flags.newRegistry());
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
