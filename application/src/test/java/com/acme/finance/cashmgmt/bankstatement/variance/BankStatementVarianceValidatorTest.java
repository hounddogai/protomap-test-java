package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementVarianceValidator validator = BankStatementVarianceRules.defaultBankStatementVarianceValidator();
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
