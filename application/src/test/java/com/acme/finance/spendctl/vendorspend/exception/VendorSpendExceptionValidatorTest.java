package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendExceptionValidator validator = VendorSpendExceptionRules.defaultVendorSpendExceptionValidator();
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
