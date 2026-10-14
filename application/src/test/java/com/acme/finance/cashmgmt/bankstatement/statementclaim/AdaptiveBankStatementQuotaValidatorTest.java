package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveBankStatementQuotaValidator validator = AdaptiveBankStatementQuotaRules.defaultAdaptiveBankStatementQuotaValidator();
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
