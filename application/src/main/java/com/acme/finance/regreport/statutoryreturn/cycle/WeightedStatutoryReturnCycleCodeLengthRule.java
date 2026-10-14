package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedStatutoryReturnCycleCodeLengthRule(int maxLength) implements WeightedStatutoryReturnCycleRule {
    @Override
    public List<String> check(WeightedStatutoryReturnCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
