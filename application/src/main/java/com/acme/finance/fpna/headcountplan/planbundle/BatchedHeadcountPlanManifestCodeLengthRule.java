package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanManifestCodeLengthRule(int maxLength) implements BatchedHeadcountPlanManifestRule {
    @Override
    public List<String> check(BatchedHeadcountPlanManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
