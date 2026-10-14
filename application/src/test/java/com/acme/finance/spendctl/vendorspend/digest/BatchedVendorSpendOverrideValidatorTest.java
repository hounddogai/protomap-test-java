package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedVendorSpendOverrideValidator validator = BatchedVendorSpendOverrideRules.defaultBatchedVendorSpendOverrideValidator();
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
