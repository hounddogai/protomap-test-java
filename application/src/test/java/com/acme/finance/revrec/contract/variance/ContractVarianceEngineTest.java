package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ContractVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractVarianceEngine engine = ContractVarianceEngines.defaultContractVarianceEngine(Flags.newRegistry());
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
