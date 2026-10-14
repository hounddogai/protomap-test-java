package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendPreferenceRequiredNotesRule(String message) implements VendorSpendPreferenceRule {
    @Override
    public List<String> check(VendorSpendPreference item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
