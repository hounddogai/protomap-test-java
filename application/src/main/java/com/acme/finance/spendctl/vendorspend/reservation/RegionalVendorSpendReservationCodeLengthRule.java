package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendReservationCodeLengthRule(
        int maxLength) implements RegionalVendorSpendReservationRule {
    @Override
    public List<String> check(RegionalVendorSpendReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
