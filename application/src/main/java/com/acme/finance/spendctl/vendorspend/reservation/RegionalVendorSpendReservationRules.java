package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVendorSpendReservationRules {
    private RegionalVendorSpendReservationRules() {}

    public static RegionalVendorSpendReservationValidator defaultRegionalVendorSpendReservationValidator() {
        return new RegionalVendorSpendReservationValidator(
                new ArrayList<>(List.of(
                        new RegionalVendorSpendReservationRegionLengthRule(1000),
                        new RegionalVendorSpendReservationCodeLengthRule(80),
                        new RegionalVendorSpendReservationRequiredInvoiceRefRule(
                                "regional vendor spend reservation needs this field"))));
    }
}
