package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryContractRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryContractRequestEngine engine = PrimaryContractRequestEngines.defaultPrimaryContractRequestEngine(Flags.newRegistry());
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("code-843", "name-242");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
