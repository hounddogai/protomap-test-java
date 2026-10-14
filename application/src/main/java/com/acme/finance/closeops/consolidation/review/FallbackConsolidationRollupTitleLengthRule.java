package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationRollupTitleLengthRule(int maxLength) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
