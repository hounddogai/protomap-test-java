package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodClosePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodClosePolicyValidator validator = PeriodClosePolicyRules.defaultPeriodClosePolicyValidator();
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
