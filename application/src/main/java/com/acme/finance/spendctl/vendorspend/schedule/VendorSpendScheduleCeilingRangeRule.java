package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendScheduleCeilingRangeRule(double min, double max) implements VendorSpendScheduleRule {
    @Override
    public List<String> check(VendorSpendSchedule item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
