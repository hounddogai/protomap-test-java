package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusRequestTitleLengthRule(int maxLength) implements SeasonalNexusRequestRule {
    @Override
    public List<String> check(SeasonalNexusRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
