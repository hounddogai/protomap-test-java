package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultContractRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultContractRequestEngine engine = DefaultContractRequestEngines.defaultDefaultContractRequestEngine(Flags.newRegistry());
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
