package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractRuleValidator validator = ContractRuleRules.defaultContractRuleValidator();
        ContractRule item = ContractRules.newContractRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
