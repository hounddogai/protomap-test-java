package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public record RenewalTierRequiredCodeRule(String message) implements RenewalTierRule {
    @Override
    public List<String> check(RenewalTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
