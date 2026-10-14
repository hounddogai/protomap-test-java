package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingVarianceRequiredLocaleRule(String message) implements FilingVarianceRule {
    @Override
    public List<String> check(FilingVariance item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
