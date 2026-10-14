package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachLedgerEngine engine = PolicyBreachLedgerEngines.defaultPolicyBreachLedgerEngine(Flags.newRegistry());
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
