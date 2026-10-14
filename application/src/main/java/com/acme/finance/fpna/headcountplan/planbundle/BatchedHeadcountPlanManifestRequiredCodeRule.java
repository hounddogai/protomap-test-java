package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanManifestRequiredCodeRule(String message) implements BatchedHeadcountPlanManifestRule {
    @Override
    public List<String> check(BatchedHeadcountPlanManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
