package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundWindowFloorValueRangeRule(double min, double max) implements RollingFundWindowRule {
    @Override
    public List<String> check(RollingFundWindow item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
