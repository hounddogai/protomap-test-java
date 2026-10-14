package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public final class LenientVendorSpendReservationRules {
    private LenientVendorSpendReservationRules() {}

    public static LenientVendorSpendReservationValidator defaultLenientVendorSpendReservationValidator() {
        return new LenientVendorSpendReservationValidator(
                new ArrayList<>(List.of(
                        new LenientVendorSpendReservationRequiredChecksumRule(
                                "lenient vendor spend reservation needs this field"),
                        new LenientVendorSpendReservationRequiredLabelRule("lenient vendor spend reservation needs this field"),
                        new LenientVendorSpendReservationCodeLengthRule(1000),
                        new LenientVendorSpendReservationGlAccountLengthRule(32),
                        new LenientVendorSpendReservationRevisionRangeRule(32, 1000),
                        new LenientVendorSpendReservationLabelLengthRule(80))));
    }
}
