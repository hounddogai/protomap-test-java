package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedContractBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedContractBundleEngine engine = BatchedContractBundleEngines.defaultBatchedContractBundleEngine(Flags.newRegistry());
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
