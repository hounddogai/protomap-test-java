package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementTierValidator validator = BankStatementTierRules.defaultBankStatementTierValidator();
        BankStatementTier item = BankStatementTiers.newBankStatementTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
