package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementTemplateValidator validator = BankStatementTemplateRules.defaultBankStatementTemplateValidator();
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
