package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptivePlanVersionRuleCodePrefixRule(String prefix) implements AdaptivePlanVersionRuleRule {
    @Override
    public List<String> check(AdaptivePlanVersionRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
