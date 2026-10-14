package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationClaimCodeLengthRule(int maxLength) implements PendingConsolidationClaimRule {
    @Override
    public List<String> check(PendingConsolidationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
