package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public record FilingTierRequiredCodeRule(String message) implements FilingTierRule {
    @Override
    public List<String> check(FilingTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
