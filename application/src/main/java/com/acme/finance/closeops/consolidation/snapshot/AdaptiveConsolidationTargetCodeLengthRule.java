package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveConsolidationTargetCodeLengthRule(int maxLength) implements AdaptiveConsolidationTargetRule {
    @Override
    public List<String> check(AdaptiveConsolidationTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
