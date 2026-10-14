package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionThresholdTimezoneLengthRule(int maxLength) implements GlobalPlanVersionThresholdRule {
    @Override
    public List<String> check(GlobalPlanVersionThreshold item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
