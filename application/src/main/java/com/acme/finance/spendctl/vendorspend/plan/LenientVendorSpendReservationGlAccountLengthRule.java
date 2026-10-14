package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendReservationGlAccountLengthRule(
        int maxLength) implements LenientVendorSpendReservationRule {
    @Override
    public List<String> check(LenientVendorSpendReservation item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
