package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationMappingCodePrefixRule(String prefix) implements ConsolidationMappingRule {
    @Override
    public List<String> check(ConsolidationMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
