package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSummaryNameLengthRule(int maxLength) implements StandalonePriceSummaryRule {
    @Override
    public List<String> check(StandalonePriceSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
