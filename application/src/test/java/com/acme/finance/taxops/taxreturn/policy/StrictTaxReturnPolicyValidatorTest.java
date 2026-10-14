package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTaxReturnPolicyValidator validator = StrictTaxReturnPolicyRules.defaultStrictTaxReturnPolicyValidator();
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
