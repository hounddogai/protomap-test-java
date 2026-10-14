package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedStatutoryReturnCycleRequiredLabelRule(
        String message) implements WeightedStatutoryReturnCycleRule {
    @Override
    public List<String> check(WeightedStatutoryReturnCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
