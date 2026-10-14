package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanManifestGlAccountLengthRule(
        int maxLength) implements ScheduledHeadcountPlanManifestRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanManifest item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
