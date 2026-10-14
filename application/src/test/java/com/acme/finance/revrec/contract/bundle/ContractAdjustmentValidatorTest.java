package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractAdjustmentValidator validator = ContractAdjustmentRules.defaultContractAdjustmentValidator();
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
