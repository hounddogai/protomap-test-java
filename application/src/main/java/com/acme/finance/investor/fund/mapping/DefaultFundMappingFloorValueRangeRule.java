package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultFundMappingFloorValueRangeRule(double min, double max) implements DefaultFundMappingRule {
    @Override
    public List<String> check(DefaultFundMapping item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
