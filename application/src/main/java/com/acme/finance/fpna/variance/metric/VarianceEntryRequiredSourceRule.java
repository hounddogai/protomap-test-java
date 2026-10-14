package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceEntryRequiredSourceRule(String message) implements VarianceEntryRule {
    @Override
    public List<String> check(VarianceEntry item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
