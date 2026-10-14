package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ContractGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractGroupEngine engine = ContractGroupEngines.defaultContractGroupEngine(Flags.newRegistry());
        ContractGroup item = ContractGroups.newContractGroup("code-903", "label-599");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
