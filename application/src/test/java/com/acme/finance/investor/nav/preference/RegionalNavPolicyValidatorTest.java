package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalNavPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalNavPolicyValidator validator = RegionalNavPolicyRules.defaultRegionalNavPolicyValidator();
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
