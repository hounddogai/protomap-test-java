package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryPlanVersionDigestCodePrefixRule(String prefix) implements PrimaryPlanVersionDigestRule {
    @Override
    public List<String> check(PrimaryPlanVersionDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
