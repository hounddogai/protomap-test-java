package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationClaimCodeLengthRule(int maxLength) implements GlobalConsolidationClaimRule {
    @Override
    public List<String> check(GlobalConsolidationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
