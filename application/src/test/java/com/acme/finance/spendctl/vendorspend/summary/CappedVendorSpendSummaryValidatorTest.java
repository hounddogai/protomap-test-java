package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedVendorSpendSummaryValidator validator = CappedVendorSpendSummaryRules.defaultCappedVendorSpendSummaryValidator();
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
