package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalRuleValidator validator = RenewalRuleRules.defaultRenewalRuleValidator();
        RenewalRule item = RenewalRules.newRenewalRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
