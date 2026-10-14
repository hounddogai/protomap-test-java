package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record AmortizationTemplateRequiredUnitRule(String message) implements AmortizationTemplateRule {
    @Override
    public List<String> check(AmortizationTemplate item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
