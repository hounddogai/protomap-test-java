package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record LenientNexusMetricCodeLengthRule(int maxLength) implements LenientNexusMetricRule {
    @Override
    public List<String> check(LenientNexusMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
