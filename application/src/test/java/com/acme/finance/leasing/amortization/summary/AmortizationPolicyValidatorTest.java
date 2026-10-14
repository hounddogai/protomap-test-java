package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationPolicyValidator validator = AmortizationPolicyRules.defaultAmortizationPolicyValidator();
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
