package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanManifestLabelLengthRule(int maxLength) implements HeadcountPlanManifestRule {
    @Override
    public List<String> check(HeadcountPlanManifest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
