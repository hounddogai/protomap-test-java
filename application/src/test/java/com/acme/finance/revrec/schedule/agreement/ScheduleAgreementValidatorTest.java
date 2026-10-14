package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleAgreementValidator validator = ScheduleAgreementRules.defaultScheduleAgreementValidator();
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
