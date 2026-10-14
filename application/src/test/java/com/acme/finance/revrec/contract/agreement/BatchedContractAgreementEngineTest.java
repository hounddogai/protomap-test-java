package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedContractAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedContractAgreementEngine engine = BatchedContractAgreementEngines.defaultBatchedContractAgreementEngine(Flags.newRegistry());
        BatchedContractAgreement item = BatchedContractAgreements.newBatchedContractAgreement("code-166", "name-531");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
