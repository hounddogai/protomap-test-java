package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledCollateralNoticeCodePrefixRule(String prefix) implements ScheduledCollateralNoticeRule {
    @Override
    public List<String> check(ScheduledCollateralNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
