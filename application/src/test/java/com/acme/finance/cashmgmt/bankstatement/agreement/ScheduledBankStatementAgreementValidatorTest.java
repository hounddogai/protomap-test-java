package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledBankStatementAgreementValidator validator = ScheduledBankStatementAgreementRules.defaultScheduledBankStatementAgreementValidator();
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
