package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveWithholdingManifestScoreRangeRule(
        double min,
        double max) implements AdaptiveWithholdingManifestRule {
    @Override
    public List<String> check(AdaptiveWithholdingManifest item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
