package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTargetScoreRangeRule(double min, double max) implements CapitalCallTargetRule {
    @Override
    public List<String> check(CapitalCallTarget item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
