package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record RegionalConsolidationPreferenceCodeLengthRule(
        int maxLength) implements RegionalConsolidationPreferenceRule {
    @Override
    public List<String> check(RegionalConsolidationPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
