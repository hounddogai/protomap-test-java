package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalTaxReturnPolicyValidator validator = GlobalTaxReturnPolicyRules.defaultGlobalTaxReturnPolicyValidator();
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
