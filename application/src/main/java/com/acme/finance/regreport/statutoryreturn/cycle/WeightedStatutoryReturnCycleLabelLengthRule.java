package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedStatutoryReturnCycleLabelLengthRule(int maxLength) implements WeightedStatutoryReturnCycleRule {
    @Override
    public List<String> check(WeightedStatutoryReturnCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
