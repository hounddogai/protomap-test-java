package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationRollupRequiredCodeRule(String message) implements AmortizationRollupRule {
    @Override
    public List<String> check(AmortizationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
