package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCycleMaximumRangeRule(double min, double max) implements StatutoryReturnCycleRule {
    @Override
    public List<String> check(StatutoryReturnCycle item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
