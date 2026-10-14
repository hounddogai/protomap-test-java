package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanManifestCodeLengthRule(
        int maxLength) implements ScheduledHeadcountPlanManifestRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
