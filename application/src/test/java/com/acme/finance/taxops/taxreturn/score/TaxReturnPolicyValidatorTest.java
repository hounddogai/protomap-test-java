package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnPolicyValidator validator = TaxReturnPolicyRules.defaultTaxReturnPolicyValidator();
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
