package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateEstimateSequenceRangeRule(int min, int max) implements DefaultTemplateEstimateRule {
    @Override
    public List<String> check(DefaultTemplateEstimate item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
