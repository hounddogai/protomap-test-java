package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanManifestCodeLengthRule(int maxLength) implements HeadcountPlanManifestRule {
    @Override
    public List<String> check(HeadcountPlanManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
