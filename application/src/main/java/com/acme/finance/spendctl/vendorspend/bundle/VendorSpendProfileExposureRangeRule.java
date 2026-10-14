package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendProfileExposureRangeRule(double min, double max) implements VendorSpendProfileRule {
    @Override
    public List<String> check(VendorSpendProfile item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
