package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusCycleCodeLengthRule(int maxLength) implements SeasonalNexusCycleRule {
    @Override
    public List<String> check(SeasonalNexusCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
