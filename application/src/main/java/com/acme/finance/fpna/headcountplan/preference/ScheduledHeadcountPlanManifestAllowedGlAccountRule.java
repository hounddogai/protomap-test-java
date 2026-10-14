package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanManifestAllowedGlAccountRule(
        List<String> allowed) implements ScheduledHeadcountPlanManifestRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is too long", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
