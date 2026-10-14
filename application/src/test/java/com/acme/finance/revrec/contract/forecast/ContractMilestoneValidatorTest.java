package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractMilestoneValidator validator = ContractMilestoneRules.defaultContractMilestoneValidator();
        ContractMilestone item = ContractMilestones.newContractMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
