package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalConsolidationRollupCodeLengthRule(int maxLength) implements SeasonalConsolidationRollupRule {
    @Override
    public List<String> check(SeasonalConsolidationRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
