package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanAdjustmentCodePrefixRule(String prefix) implements HeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(HeadcountPlanAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
