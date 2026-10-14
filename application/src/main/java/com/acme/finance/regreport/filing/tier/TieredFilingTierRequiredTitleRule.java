package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFilingTierRequiredTitleRule(String message) implements TieredFilingTierRule {
    @Override
    public List<String> check(TieredFilingTier item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
