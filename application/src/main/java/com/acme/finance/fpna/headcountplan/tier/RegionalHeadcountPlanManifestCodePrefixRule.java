package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalHeadcountPlanManifestCodePrefixRule(String prefix) implements RegionalHeadcountPlanManifestRule {
    @Override
    public List<String> check(RegionalHeadcountPlanManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
