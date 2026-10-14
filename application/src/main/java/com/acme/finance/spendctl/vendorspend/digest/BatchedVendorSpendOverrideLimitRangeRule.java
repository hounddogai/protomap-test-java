package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendOverrideLimitRangeRule(int min, int max) implements BatchedVendorSpendOverrideRule {
    @Override
    public List<String> check(BatchedVendorSpendOverride item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
