package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnThresholdRequiredCategoryRule(String message) implements StatutoryReturnThresholdRule {
    @Override
    public List<String> check(StatutoryReturnThreshold item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
