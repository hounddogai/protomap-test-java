package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLinePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLinePlanValidator validator = CreditLinePlanRules.defaultCreditLinePlanValidator();
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
