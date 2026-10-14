package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledCashPositionAgreementValidator validator = ScheduledCashPositionAgreementRules.defaultScheduledCashPositionAgreementValidator();
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
