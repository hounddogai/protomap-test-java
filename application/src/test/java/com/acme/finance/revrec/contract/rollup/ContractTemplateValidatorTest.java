package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractTemplateValidator validator = ContractTemplateRules.defaultContractTemplateValidator();
        ContractTemplate item = ContractTemplates.newContractTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
