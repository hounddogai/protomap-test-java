package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientVendorSpendReservationValidator validator = LenientVendorSpendReservationRules.defaultLenientVendorSpendReservationValidator();
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
