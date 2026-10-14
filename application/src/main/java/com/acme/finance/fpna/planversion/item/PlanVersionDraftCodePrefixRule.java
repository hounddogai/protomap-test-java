package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionDraftCodePrefixRule(String prefix) implements PlanVersionDraftRule {
    @Override
    public List<String> check(PlanVersionDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
