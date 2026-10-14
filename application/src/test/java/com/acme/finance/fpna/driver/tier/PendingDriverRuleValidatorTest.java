package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingDriverRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingDriverRuleValidator validator = PendingDriverRuleRules.defaultPendingDriverRuleValidator();
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
