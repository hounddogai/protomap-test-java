package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public record NavTierRequiredEntityCodeRule(String message) implements NavTierRule {
    @Override
    public List<String> check(NavTier item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
