package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationTemplateRatioRangeRule(
        double min,
        double max) implements PendingAmortizationTemplateRule {
    @Override
    public List<String> check(PendingAmortizationTemplate item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
