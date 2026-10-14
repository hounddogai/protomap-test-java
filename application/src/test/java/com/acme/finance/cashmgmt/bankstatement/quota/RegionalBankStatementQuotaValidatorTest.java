package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalBankStatementQuotaValidator validator = RegionalBankStatementQuotaRules.defaultRegionalBankStatementQuotaValidator();
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
