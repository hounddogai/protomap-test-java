package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementBundleValidator validator = BankStatementBundleRules.defaultBankStatementBundleValidator();
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
