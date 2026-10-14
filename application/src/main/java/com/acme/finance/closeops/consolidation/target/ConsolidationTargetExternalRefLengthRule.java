package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationTargetExternalRefLengthRule(int maxLength) implements ConsolidationTargetRule {
    @Override
    public List<String> check(ConsolidationTarget item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
