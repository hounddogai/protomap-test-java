package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationClaimSourceLengthRule(int maxLength) implements GlobalConsolidationClaimRule {
    @Override
    public List<String> check(GlobalConsolidationClaim item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
