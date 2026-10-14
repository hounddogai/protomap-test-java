package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendOverrideWeightRangeRule(double min, double max) implements VendorSpendOverrideRule {
    @Override
    public List<String> check(VendorSpendOverride item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
