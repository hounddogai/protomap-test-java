package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionRequestCodePrefixRule(String prefix) implements PlanVersionRequestRule {
    @Override
    public List<String> check(PlanVersionRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
