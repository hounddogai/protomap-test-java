package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationTargetCodeLengthRule(int maxLength) implements StrictConsolidationTargetRule {
    @Override
    public List<String> check(StrictConsolidationTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
