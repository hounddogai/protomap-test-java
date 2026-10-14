package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationClaimRequiredLocaleRule(String message) implements EliminationClaimRule {
    @Override
    public List<String> check(EliminationClaim item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
