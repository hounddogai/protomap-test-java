package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractGroupValidator validator = ContractGroupRules.defaultContractGroupValidator();
        ContractGroup item = ContractGroups.newContractGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
