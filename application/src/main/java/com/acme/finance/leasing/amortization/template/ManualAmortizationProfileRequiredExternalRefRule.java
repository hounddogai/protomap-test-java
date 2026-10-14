package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationProfileRequiredExternalRefRule(
        String message) implements ManualAmortizationProfileRule {
    @Override
    public List<String> check(ManualAmortizationProfile item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
