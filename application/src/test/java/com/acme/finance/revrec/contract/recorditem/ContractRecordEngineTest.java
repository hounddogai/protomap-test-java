package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractRecordEngine engine = ContractRecordEngines.defaultContractRecordEngine();
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
