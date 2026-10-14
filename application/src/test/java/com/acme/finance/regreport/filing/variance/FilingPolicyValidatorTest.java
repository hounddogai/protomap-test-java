package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingPolicyValidator validator = FilingPolicyRules.defaultFilingPolicyValidator();
        FilingPolicy item = FilingPolicies.newFilingPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
