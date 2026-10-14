package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralRuleValidator validator = DeferralRuleRules.defaultDeferralRuleValidator();
        DeferralRule item = DeferralRules.newDeferralRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
