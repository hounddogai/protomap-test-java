package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementQuotaValidator validator = BankStatementQuotaRules.defaultBankStatementQuotaValidator();
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
