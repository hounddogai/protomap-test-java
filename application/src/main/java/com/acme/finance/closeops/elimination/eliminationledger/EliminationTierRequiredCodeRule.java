package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationTierRequiredCodeRule(String message) implements EliminationTierRule {
    @Override
    public List<String> check(EliminationTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
