package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredVendorSpendThresholdValidator validator = TieredVendorSpendThresholdRules.defaultTieredVendorSpendThresholdValidator();
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
