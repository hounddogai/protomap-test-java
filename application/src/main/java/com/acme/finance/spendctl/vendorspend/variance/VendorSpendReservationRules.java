package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendReservationRules {
    private VendorSpendReservationRules() {}

    public static VendorSpendReservationValidator defaultVendorSpendReservationValidator() {
        return new VendorSpendReservationValidator(
                new ArrayList<>(List.of(
                        new VendorSpendReservationRequiredCodeRule("vendor spend reservation needs an entry"),
                        new VendorSpendReservationRequiredGlAccountRule("vendor spend reservation needs an entry"),
                        new VendorSpendReservationRequiredLabelRule("vendor spend reservation needs this field"))));
    }
}
