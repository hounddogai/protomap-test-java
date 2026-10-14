package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendBaselineScoreRangeRule(double min, double max) implements VendorSpendBaselineRule {
    @Override
    public List<String> check(VendorSpendBaseline item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
