package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationTargetCodeLengthRule(int maxLength) implements BatchedConsolidationTargetRule {
    @Override
    public List<String> check(BatchedConsolidationTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
