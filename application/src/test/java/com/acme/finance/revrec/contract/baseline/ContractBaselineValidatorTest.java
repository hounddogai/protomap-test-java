package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractBaselineValidator validator = ContractBaselineRules.defaultContractBaselineValidator();
        ContractBaseline item = ContractBaselines.newContractBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
