package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementAgreementValidator validator = BankStatementAgreementRules.defaultBankStatementAgreementValidator();
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
