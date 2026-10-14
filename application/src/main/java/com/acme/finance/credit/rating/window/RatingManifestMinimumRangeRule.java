package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingManifestMinimumRangeRule(double min, double max) implements RatingManifestRule {
    @Override
    public List<String> check(RatingManifest item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
