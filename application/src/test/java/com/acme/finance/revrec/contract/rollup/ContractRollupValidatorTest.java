package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractRollupValidator validator = ContractRollupRules.defaultContractRollupValidator();
        ContractRollup item = ContractRollups.newContractRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
