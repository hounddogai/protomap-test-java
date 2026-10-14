package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendPlanCostRangeRule(double min, double max) implements DefaultVendorSpendPlanRule {
    @Override
    public List<String> check(DefaultVendorSpendPlan item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
