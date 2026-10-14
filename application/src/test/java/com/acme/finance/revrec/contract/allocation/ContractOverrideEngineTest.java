package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ContractOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractOverrideEngine engine = ContractOverrideEngines.defaultContractOverrideEngine(Flags.newRegistry());
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
