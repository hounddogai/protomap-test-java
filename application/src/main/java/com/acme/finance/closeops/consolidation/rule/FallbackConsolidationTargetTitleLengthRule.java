package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationTargetTitleLengthRule(int maxLength) implements FallbackConsolidationTargetRule {
    @Override
    public List<String> check(FallbackConsolidationTarget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
