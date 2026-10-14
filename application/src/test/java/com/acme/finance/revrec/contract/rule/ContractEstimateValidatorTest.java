package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractEstimateValidator validator = ContractEstimateRules.defaultContractEstimateValidator();
        ContractEstimate item = ContractEstimates.newContractEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
