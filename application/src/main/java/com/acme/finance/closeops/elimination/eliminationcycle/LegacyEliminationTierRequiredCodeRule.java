package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationTierRequiredCodeRule(String message) implements LegacyEliminationTierRule {
    @Override
    public List<String> check(LegacyEliminationTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
