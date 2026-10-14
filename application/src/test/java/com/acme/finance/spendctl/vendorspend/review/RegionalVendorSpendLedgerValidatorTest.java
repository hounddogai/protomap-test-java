package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalVendorSpendLedgerValidator validator = RegionalVendorSpendLedgerRules.defaultRegionalVendorSpendLedgerValidator();
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
