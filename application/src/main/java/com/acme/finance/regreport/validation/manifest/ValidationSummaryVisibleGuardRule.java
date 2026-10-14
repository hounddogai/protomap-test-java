package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationSummaryVisibleGuardRule(int limit) implements ValidationSummaryRule {
    @Override
    public List<String> check(ValidationSummary item) {
        if (item.isVisible() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while visible", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
