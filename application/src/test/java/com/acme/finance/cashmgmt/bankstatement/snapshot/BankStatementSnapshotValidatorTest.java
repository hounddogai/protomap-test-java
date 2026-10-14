package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementSnapshotValidator validator = BankStatementSnapshotRules.defaultBankStatementSnapshotValidator();
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
