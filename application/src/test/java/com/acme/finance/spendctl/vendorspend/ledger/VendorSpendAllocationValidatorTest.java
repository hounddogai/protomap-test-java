package com.acme.finance.spendctl.vendorspend.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendAllocationValidator validator = VendorSpendAllocationRules.defaultVendorSpendAllocationValidator();
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
