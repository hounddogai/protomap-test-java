package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavMappingRequiredEntityCodeRule(String message) implements SeasonalNavMappingRule {
    @Override
    public List<String> check(SeasonalNavMapping item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
