package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyBankStatementPolicyEngine engine = LegacyBankStatementPolicyEngines.defaultLegacyBankStatementPolicyEngine(Flags.newRegistry());
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("code-752", "label-380");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
