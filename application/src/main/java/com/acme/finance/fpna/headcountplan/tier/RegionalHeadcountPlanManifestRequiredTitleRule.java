package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanManifestRequiredTitleRule(
        String message) implements RegionalHeadcountPlanManifestRule {
    @Override
    public List<String> check(RegionalHeadcountPlanManifest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
