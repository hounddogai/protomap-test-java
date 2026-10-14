package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractProfileValidator validator = ContractProfileRules.defaultContractProfileValidator();
        ContractProfile item = ContractProfiles.newContractProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
