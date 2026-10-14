package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public record CollateralAssignmentDiscountRangeRule(double min, double max) implements CollateralAssignmentRule {
    @Override
    public List<String> check(CollateralAssignment item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
