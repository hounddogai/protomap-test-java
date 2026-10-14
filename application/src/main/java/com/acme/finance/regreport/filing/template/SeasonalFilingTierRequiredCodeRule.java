package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingTierRequiredCodeRule(String message) implements SeasonalFilingTierRule {
    @Override
    public List<String> check(SeasonalFilingTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
