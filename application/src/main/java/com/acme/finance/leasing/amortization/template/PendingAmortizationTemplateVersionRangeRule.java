package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationTemplateVersionRangeRule(int min, int max) implements PendingAmortizationTemplateRule {
    @Override
    public List<String> check(PendingAmortizationTemplate item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
