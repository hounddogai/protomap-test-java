package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanManifestExpiresAtRangeRule(
        int min,
        int max) implements BatchedHeadcountPlanManifestRule {
    @Override
    public List<String> check(BatchedHeadcountPlanManifest item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
