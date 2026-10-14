package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavManifestUpdatedAtRangeRule(int min, int max) implements NavManifestRule {
    @Override
    public List<String> check(NavManifest item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
