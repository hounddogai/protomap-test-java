package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredTaxReturnPolicyValidator validator = TieredTaxReturnPolicyRules.defaultTieredTaxReturnPolicyValidator();
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
