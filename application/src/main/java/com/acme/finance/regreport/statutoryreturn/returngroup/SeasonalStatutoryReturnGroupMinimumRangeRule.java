package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnGroupMinimumRangeRule(
        double min,
        double max) implements SeasonalStatutoryReturnGroupRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnGroup item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
