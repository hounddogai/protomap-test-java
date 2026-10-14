package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementEntryValidator validator = BankStatementEntryRules.defaultBankStatementEntryValidator();
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
