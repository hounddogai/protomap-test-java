package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavGroupRequiredSourceRule(String message) implements SeasonalNavGroupRule {
    @Override
    public List<String> check(SeasonalNavGroup item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
