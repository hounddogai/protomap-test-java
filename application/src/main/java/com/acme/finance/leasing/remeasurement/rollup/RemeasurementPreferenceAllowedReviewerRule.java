package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementPreferenceAllowedReviewerRule(List<String> allowed) implements RemeasurementPreferenceRule {
    @Override
    public List<String> check(RemeasurementPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is duplicated", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
