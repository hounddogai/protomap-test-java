package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateEstimateInterestRateRangeRule(
        double min,
        double max) implements AdaptiveTemplateEstimateRule {
    @Override
    public List<String> check(AdaptiveTemplateEstimate item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
