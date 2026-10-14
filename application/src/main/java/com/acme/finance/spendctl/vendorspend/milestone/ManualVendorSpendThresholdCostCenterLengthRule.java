package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendThresholdCostCenterLengthRule(int maxLength) implements ManualVendorSpendThresholdRule {
    @Override
    public List<String> check(ManualVendorSpendThreshold item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
