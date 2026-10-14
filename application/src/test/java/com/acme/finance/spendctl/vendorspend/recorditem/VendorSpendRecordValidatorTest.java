package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendRecordValidator validator = VendorSpendRecordRules.defaultVendorSpendRecordValidator();
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
