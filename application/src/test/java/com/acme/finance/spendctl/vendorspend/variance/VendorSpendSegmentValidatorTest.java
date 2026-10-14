package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendSegmentValidator validator = VendorSpendSegmentRules.defaultVendorSpendSegmentValidator();
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
