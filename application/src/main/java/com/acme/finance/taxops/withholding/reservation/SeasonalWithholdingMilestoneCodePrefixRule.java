package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalWithholdingMilestoneCodePrefixRule(String prefix) implements SeasonalWithholdingMilestoneRule {
    @Override
    public List<String> check(SeasonalWithholdingMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
