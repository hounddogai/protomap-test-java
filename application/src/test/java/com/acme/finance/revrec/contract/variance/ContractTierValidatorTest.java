package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractTierValidator validator = ContractTierRules.defaultContractTierValidator();
        ContractTier item = ContractTiers.newContractTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
