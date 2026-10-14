package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendEntryCostRangeRule(double min, double max) implements VendorSpendEntryRule {
    @Override
    public List<String> check(VendorSpendEntry item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
