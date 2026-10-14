package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationClaimNameLengthRule(int maxLength) implements PendingConsolidationClaimRule {
    @Override
    public List<String> check(PendingConsolidationClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
