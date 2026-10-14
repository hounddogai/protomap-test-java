package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSummaryRequiredCodeRule(String message) implements StandalonePriceSummaryRule {
    @Override
    public List<String> check(StandalonePriceSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
