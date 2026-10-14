package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementBundleEngine engine = BankStatementBundleEngines.defaultBankStatementBundleEngine(Flags.newRegistry());
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("code-937", "label-677");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
