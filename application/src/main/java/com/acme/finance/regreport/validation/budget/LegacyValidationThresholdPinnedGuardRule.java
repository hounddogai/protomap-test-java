package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationThresholdPinnedGuardRule(double limit) implements LegacyValidationThresholdRule {
    @Override
    public List<String> check(LegacyValidationThreshold item) {
        if (item.isPinned() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while pinned", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
