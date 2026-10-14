package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionThresholdTitleLengthRule(int maxLength) implements TieredPlanVersionThresholdRule {
    @Override
    public List<String> check(TieredPlanVersionThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
