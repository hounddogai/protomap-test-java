package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationRollupTitleLengthRule(int maxLength) implements GlobalConsolidationRollupRule {
    @Override
    public List<String> check(GlobalConsolidationRollup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
