package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendThresholdGlAccountLengthRule(int maxLength) implements GlobalVendorSpendThresholdRule {
    @Override
    public List<String> check(GlobalVendorSpendThreshold item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
