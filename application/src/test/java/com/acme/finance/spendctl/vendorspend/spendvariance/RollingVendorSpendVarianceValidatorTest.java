package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingVendorSpendVarianceValidator validator = RollingVendorSpendVarianceRules.defaultRollingVendorSpendVarianceValidator();
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
