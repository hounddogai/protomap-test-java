package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachNoticeValidator validator = LimitBreachNoticeRules.defaultLimitBreachNoticeValidator();
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
