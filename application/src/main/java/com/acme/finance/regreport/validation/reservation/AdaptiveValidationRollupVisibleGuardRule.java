package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationRollupVisibleGuardRule(int limit) implements AdaptiveValidationRollupRule {
    @Override
    public List<String> check(AdaptiveValidationRollup item) {
        if (item.isVisible() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while visible", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
