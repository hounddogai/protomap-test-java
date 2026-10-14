package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralScheduleCodePrefixRule(String prefix) implements DeferralScheduleRule {
    @Override
    public List<String> check(DeferralSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
