package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationTargetNameLengthRule(int maxLength) implements StrictConsolidationTargetRule {
    @Override
    public List<String> check(StrictConsolidationTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
