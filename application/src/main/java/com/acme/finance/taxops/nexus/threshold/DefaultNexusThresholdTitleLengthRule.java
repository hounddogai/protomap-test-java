package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusThresholdTitleLengthRule(int maxLength) implements DefaultNexusThresholdRule {
    @Override
    public List<String> check(DefaultNexusThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
