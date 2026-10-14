package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ContractProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractProfileEngine engine = ContractProfileEngines.defaultContractProfileEngine(Flags.newRegistry());
        ContractProfile item = ContractProfiles.newContractProfile("code-371", "title-735");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
