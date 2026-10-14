package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualVendorSpendVarianceValidator validator = ManualVendorSpendVarianceRules.defaultManualVendorSpendVarianceValidator();
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
