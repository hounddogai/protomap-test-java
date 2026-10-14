package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureThresholdAllowedReviewerRule(List<String> allowed) implements ExposureThresholdRule {
    @Override
    public List<String> check(ExposureThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is too long", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
