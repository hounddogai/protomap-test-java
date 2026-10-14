package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAdjustmentCodeLengthRule(int maxLength) implements ConsolidationAdjustmentRule {
    @Override
    public List<String> check(ConsolidationAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
