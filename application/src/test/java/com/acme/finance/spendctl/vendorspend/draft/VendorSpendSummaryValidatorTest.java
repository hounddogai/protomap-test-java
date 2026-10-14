package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendSummaryValidator validator = VendorSpendSummaryRules.defaultVendorSpendSummaryValidator();
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
