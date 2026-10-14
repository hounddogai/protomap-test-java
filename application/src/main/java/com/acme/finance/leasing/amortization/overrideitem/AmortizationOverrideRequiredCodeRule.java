package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AmortizationOverrideRequiredCodeRule(String message) implements AmortizationOverrideRule {
    @Override
    public List<String> check(AmortizationOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
