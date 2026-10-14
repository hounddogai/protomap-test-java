package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavMappingRequiredCodeRule(String message) implements SeasonalNavMappingRule {
    @Override
    public List<String> check(SeasonalNavMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
