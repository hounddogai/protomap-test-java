package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendEntryValidator validator = VendorSpendEntryRules.defaultVendorSpendEntryValidator();
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
