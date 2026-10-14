package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateSlotThresholdRangeRule(double min, double max) implements AdaptiveTemplateSlotRule {
    @Override
    public List<String> check(AdaptiveTemplateSlot item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
