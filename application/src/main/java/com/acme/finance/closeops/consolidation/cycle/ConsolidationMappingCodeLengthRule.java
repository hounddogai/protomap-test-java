package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationMappingCodeLengthRule(int maxLength) implements ConsolidationMappingRule {
    @Override
    public List<String> check(ConsolidationMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
