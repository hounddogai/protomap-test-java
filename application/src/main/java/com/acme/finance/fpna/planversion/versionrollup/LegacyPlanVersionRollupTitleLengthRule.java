package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionRollupTitleLengthRule(int maxLength) implements LegacyPlanVersionRollupRule {
    @Override
    public List<String> check(LegacyPlanVersionRollup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
