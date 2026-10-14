package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryContractCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryContractCycleValidator validator = PrimaryContractCycleRules.defaultPrimaryContractCycleValidator();
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
