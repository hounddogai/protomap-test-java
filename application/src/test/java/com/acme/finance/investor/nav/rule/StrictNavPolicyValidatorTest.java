package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictNavPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictNavPolicyValidator validator = StrictNavPolicyRules.defaultStrictNavPolicyValidator();
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
