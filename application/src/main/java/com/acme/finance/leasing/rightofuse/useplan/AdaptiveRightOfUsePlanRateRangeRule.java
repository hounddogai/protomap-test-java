package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUsePlanRateRangeRule(double min, double max) implements AdaptiveRightOfUsePlanRule {
    @Override
    public List<String> check(AdaptiveRightOfUsePlan item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
