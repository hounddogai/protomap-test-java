package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavMappingTitleLengthRule(int maxLength) implements SeasonalNavMappingRule {
    @Override
    public List<String> check(SeasonalNavMapping item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
