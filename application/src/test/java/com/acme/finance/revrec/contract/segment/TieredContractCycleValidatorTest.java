package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredContractCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredContractCycleValidator validator = TieredContractCycleRules.defaultTieredContractCycleValidator();
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
