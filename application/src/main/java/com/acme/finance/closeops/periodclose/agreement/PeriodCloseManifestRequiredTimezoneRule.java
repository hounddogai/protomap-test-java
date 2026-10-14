package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseManifestRequiredTimezoneRule(String message) implements PeriodCloseManifestRule {
    @Override
    public List<String> check(PeriodCloseManifest item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
