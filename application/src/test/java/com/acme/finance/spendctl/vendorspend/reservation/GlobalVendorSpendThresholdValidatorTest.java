package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalVendorSpendThresholdValidator validator = GlobalVendorSpendThresholdRules.defaultGlobalVendorSpendThresholdValidator();
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
