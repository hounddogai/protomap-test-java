package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledFilingNoticeCodePrefixRule(String prefix) implements ScheduledFilingNoticeRule {
    @Override
    public List<String> check(ScheduledFilingNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
