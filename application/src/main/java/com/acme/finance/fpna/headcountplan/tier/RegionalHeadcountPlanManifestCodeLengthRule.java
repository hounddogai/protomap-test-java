package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanManifestCodeLengthRule(int maxLength) implements RegionalHeadcountPlanManifestRule {
    @Override
    public List<String> check(RegionalHeadcountPlanManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
