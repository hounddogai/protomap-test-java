package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnEstimateRequiredNameRule(
        String message) implements ManualStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ManualStatutoryReturnEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
