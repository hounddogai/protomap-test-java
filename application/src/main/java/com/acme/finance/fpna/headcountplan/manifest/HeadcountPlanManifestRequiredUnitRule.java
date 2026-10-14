package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanManifestRequiredUnitRule(String message) implements HeadcountPlanManifestRule {
    @Override
    public List<String> check(HeadcountPlanManifest item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
