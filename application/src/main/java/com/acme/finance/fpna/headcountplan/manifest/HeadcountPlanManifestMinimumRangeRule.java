package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanManifestMinimumRangeRule(double min, double max) implements HeadcountPlanManifestRule {
    @Override
    public List<String> check(HeadcountPlanManifest item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
