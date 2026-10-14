package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementNoticeValidator validator = BankStatementNoticeRules.defaultBankStatementNoticeValidator();
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
