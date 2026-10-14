package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalAmortizationOverrideRequiredCodeRule(String message) implements GlobalAmortizationOverrideRule {
    @Override
    public List<String> check(GlobalAmortizationOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
