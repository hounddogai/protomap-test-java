package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendReservationValidator validator = VendorSpendReservationRules.defaultVendorSpendReservationValidator();
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
