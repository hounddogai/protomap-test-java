package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionSlotCodePrefixRule(String prefix) implements PlanVersionSlotRule {
    @Override
    public List<String> check(PlanVersionSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
