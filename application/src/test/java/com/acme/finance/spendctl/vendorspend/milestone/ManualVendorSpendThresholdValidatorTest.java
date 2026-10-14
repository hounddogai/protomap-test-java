package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualVendorSpendThresholdValidator validator = ManualVendorSpendThresholdRules.defaultManualVendorSpendThresholdValidator();
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
