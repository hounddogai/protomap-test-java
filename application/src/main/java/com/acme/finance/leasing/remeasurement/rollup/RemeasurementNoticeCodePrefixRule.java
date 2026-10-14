package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementNoticeCodePrefixRule(String prefix) implements RemeasurementNoticeRule {
    @Override
    public List<String> check(RemeasurementNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
