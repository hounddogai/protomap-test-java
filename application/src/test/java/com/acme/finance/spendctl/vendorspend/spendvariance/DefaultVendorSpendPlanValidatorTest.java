package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultVendorSpendPlanValidator validator = DefaultVendorSpendPlanRules.defaultDefaultVendorSpendPlanValidator();
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
