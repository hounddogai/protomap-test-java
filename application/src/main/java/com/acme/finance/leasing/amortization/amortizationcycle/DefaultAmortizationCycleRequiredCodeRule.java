package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultAmortizationCycleRequiredCodeRule(String message) implements DefaultAmortizationCycleRule {
    @Override
    public List<String> check(DefaultAmortizationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
