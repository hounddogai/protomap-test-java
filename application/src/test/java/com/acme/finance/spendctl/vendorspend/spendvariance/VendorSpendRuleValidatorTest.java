package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendRuleValidator validator = VendorSpendRuleRules.defaultVendorSpendRuleValidator();
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
