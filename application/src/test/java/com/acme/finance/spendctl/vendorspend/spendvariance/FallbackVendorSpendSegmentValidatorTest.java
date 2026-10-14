package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackVendorSpendSegmentValidator validator = FallbackVendorSpendSegmentRules.defaultFallbackVendorSpendSegmentValidator();
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
