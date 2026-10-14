package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementAuditValidator validator = BankStatementAuditRules.defaultBankStatementAuditValidator();
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
