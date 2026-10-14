package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCashPositionManifestAttemptsRangeRule(
        int min,
        int max) implements PrimaryCashPositionManifestRule {
    @Override
    public List<String> check(PrimaryCashPositionManifest item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
