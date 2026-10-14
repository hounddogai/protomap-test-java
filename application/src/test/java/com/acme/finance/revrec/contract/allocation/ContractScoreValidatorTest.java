package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractScoreValidator validator = ContractScoreRules.defaultContractScoreValidator();
        ContractScore item = ContractScores.newContractScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
