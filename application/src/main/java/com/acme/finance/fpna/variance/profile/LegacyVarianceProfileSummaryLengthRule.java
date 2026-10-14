package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceProfileSummaryLengthRule(int maxLength) implements LegacyVarianceProfileRule {
    @Override
    public List<String> check(LegacyVarianceProfile item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
