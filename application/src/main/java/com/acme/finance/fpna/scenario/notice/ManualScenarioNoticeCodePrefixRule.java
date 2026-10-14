package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualScenarioNoticeCodePrefixRule(String prefix) implements ManualScenarioNoticeRule {
    @Override
    public List<String> check(ManualScenarioNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
