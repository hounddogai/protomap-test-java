package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusSummaryRequiredCurrencyRule(String message) implements AdaptiveNexusSummaryRule {
    @Override
    public List<String> check(AdaptiveNexusSummary item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
