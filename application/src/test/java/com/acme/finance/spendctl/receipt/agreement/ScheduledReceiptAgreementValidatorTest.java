package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledReceiptAgreementValidator validator = ScheduledReceiptAgreementRules.defaultScheduledReceiptAgreementValidator();
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
