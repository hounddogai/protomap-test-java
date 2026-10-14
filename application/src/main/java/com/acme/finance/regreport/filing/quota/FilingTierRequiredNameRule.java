package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public record FilingTierRequiredNameRule(String message) implements FilingTierRule {
    @Override
    public List<String> check(FilingTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
