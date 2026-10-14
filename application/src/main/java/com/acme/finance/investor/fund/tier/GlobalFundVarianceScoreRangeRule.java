package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundVarianceScoreRangeRule(double min, double max) implements GlobalFundVarianceRule {
    @Override
    public List<String> check(GlobalFundVariance item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
