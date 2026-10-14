package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnThresholdRequiredNameRule(
        String message) implements RollingStatutoryReturnThresholdRule {
    @Override
    public List<String> check(RollingStatutoryReturnThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
